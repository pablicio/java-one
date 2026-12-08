// Capítulo 20 — três respostas da captura, conferidas pelo compilador.
// java CapturaSelada.java
public class CapturaSelada {

    sealed interface CaptureResult permits Approved, Declined, Unknown {}

    record Approved(String authorization) implements CaptureResult {}

    record Declined(String authorization) implements CaptureResult {}

    record Unknown(String cause) implements CaptureResult {}

    static String decidir(long orderId, CaptureResult r) {
        // Acrescente "record Chargeback(...) implements CaptureResult"
        // à lista permits e este switch deixa de compilar.
        return switch (r) {
            case Approved a -> "pedido " + orderId
                    + " CONFIRMADO, autorização " + a.authorization();
            case Declined d -> "pedido " + orderId
                    + " PAGAMENTO_RECUSADO (" + d.authorization() + ")";
            case Unknown u -> "pedido " + orderId
                    + " segue AGUARDANDO_PAGAMENTO: " + u.cause();
        };
    }

    public static void main(String[] args) {
        System.out.println(decidir(881, new Approved("ok-881")));
        System.out.println(decidir(902, new Unknown("ResourceAccessException")));
        System.out.println(decidir(903, new Declined("nao-903")));
    }
}
