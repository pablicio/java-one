// Capítulo 38 — threads virtuais sem teto contra um pool de 10 conexões.
// java SemaforoBanco.java
// Escala: 600 requisições, "consulta" de 80 ms, pool de 10 conexões.
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class SemaforoBanco {

    static final Semaphore POOL = new Semaphore(10); // o pool do Hikari
    static final Semaphore TETO = new Semaphore(40); // a correção do capítulo

    static long consulta() throws InterruptedException {
        long t0 = System.nanoTime();
        POOL.acquire(); // o span hikari.acquire
        long espera = (System.nanoTime() - t0) / 1_000_000;
        try {
            Thread.sleep(80); // o Postgres lento
        } finally {
            POOL.release();
        }
        return espera;
    }

    static void rodada(String nome, boolean comTeto) {
        var pior = new AtomicInteger();
        var recusadas = new AtomicInteger();
        long t0 = System.nanoTime();
        try (var fios = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 600; i++) {
                fios.submit(() -> {
                    if (comTeto && !TETO.tryAcquire(200, TimeUnit.MILLISECONDS)) {
                        recusadas.incrementAndGet(); // 503 com Retry-After
                        return null;
                    }
                    try {
                        pior.accumulateAndGet((int) consulta(), Math::max);
                    } finally {
                        if (comTeto) TETO.release();
                    }
                    return null;
                });
            }
        }
        System.out.printf(
                "%-9s pior espera por conexão %5d ms, respostas 503: %3d, total %d ms%n",
                nome, pior.get(), recusadas.get(),
                (System.nanoTime() - t0) / 1_000_000);
    }

    public static void main(String[] args) {
        rodada("sem teto", false);
        rodada("com teto", true);
        long ttl = 60 + ThreadLocalRandom.current().nextInt(0, 10);
        System.out.println("TTL com jitter desta chave do cache: " + ttl + " s");
    }
}
