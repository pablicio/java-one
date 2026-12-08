// Capítulo 17 — o poller preso no SMTP, com um fio e com threads virtuais.
// java PollerVirtual.java
// Tempos em escala (SMTP 400 ms, PagueBem 800 ms) para rodar rápido.
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.Executors;

public class PollerVirtual {

    record Task(long orderId, String type) {}

    static void executar(Task t, Instant inicio) {
        long ms = t.type().equals("EMAIL") ? 400 : 800;
        System.out.printf("%5d ms  %s %d começou  [%s]%n",
                Duration.between(inicio, Instant.now()).toMillis(),
                t.type(), t.orderId(), Thread.currentThread());
        try {
            Thread.sleep(ms); // a espera de rede, simulada
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        List<Task> pendentes = List.of(
                new Task(881, "EMAIL"), new Task(882, "CAPTURE"));

        System.out.println("== um fio só (o poller do capítulo)");
        Instant inicio = Instant.now();
        for (Task t : pendentes) executar(t, inicio);

        System.out.println("== um fio virtual por task");
        Instant inicio2 = Instant.now();
        try (var fios = Executors.newVirtualThreadPerTaskExecutor()) {
            for (Task t : pendentes) fios.submit(() -> executar(t, inicio2));
        } // close() espera todas as tasks

        System.out.println("== 100 e-mails de 400 ms em threads virtuais");
        Instant inicio3 = Instant.now();
        try (var fios = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100; i++) {
                fios.submit(() -> {
                    Thread.sleep(400);
                    return null;
                });
            }
        }
        System.out.printf("terminou em %d ms%n",
                Duration.between(inicio3, Instant.now()).toMillis());
    }
}
