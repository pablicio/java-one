// Capítulo 13 — o relatório que formatava dezoito mil vezes.
// java RelatorioLento.java
// Para gravar um JFR enquanto ele roda (noutro terminal):
//   jcmd <pid> JFR.start name=relatorio settings=profile duration=30s filename=relatorio.jfr
// Para medir com rigor, use o FormatBenchmark do capítulo, com JMH.
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RelatorioLento {

    static final Locale BR = Locale.forLanguageTag("pt-BR");
    static final DateTimeFormatter DATA = DateTimeFormatter
            .ofPattern("dd/MM/yyyy HH:mm")
            .withZone(ZoneId.of("America/Sao_Paulo"));

    record OrderReportRow(Long id, String cliente, BigDecimal total, Instant at) {

        String formattedAntigo() {
            NumberFormat moeda = NumberFormat.getCurrencyInstance(BR);
            DateTimeFormatter data = DateTimeFormatter
                    .ofPattern("dd/MM/yyyy HH:mm")
                    .withZone(ZoneId.of("America/Sao_Paulo"));
            return String.format("%d;%s;%s;%s",
                    id, cliente, moeda.format(total), data.format(at));
        }

        String formatted(NumberFormat moeda) {
            return id + ";" + cliente + ";"
                    + moeda.format(total) + ";" + DATA.format(at);
        }
    }

    public static void main(String[] args) {
        List<OrderReportRow> linhas = new ArrayList<>();
        for (long i = 0; i < 18_000; i++) {
            linhas.add(new OrderReportRow(i, "cliente " + i,
                    new BigDecimal("270.00"), Instant.now()));
        }
        for (int rodada = 1; rodada <= 5; rodada++) {
            long t0 = System.nanoTime();
            long tamanho = 0;
            for (var l : linhas) tamanho += l.formattedAntigo().length();
            long t1 = System.nanoTime();
            NumberFormat moeda = NumberFormat.getCurrencyInstance(BR);
            for (var l : linhas) tamanho += l.formatted(moeda).length();
            long t2 = System.nanoTime();
            System.out.printf("rodada %d: antigo %d ms, novo %d ms (%d chars)%n",
                    rodada, (t1 - t0) / 1_000_000, (t2 - t1) / 1_000_000, tamanho);
        }
        System.out.println("Número de bolso, sem aquecimento controlado. "
                + "O JMH, como no capítulo, mede direito.");
    }
}
