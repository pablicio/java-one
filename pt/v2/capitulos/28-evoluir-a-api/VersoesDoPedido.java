// Capítulo 28 — o mesmo pedido, duas versões de JSON na borda.
// java VersoesDoPedido.java
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public class VersoesDoPedido {

    record Money(BigDecimal valor, Currency moeda) {
        Money {
            Objects.requireNonNull(valor);
            Objects.requireNonNull(moeda);
        }
    }

    record Order(Long id, String status, Money total) {}

    record OrderV1(Long id, String status, BigDecimal total) {
        static OrderV1 de(Order o) {
            return new OrderV1(o.id(), o.status(), o.total().valor());
        }
    }

    record MoneyJson(String valor, String moeda) {
        static MoneyJson de(Money m) {
            return new MoneyJson(m.valor().toPlainString(),
                    m.moeda().getCurrencyCode());
        }
    }

    record OrderV2(Long id, String status, MoneyJson total) {
        static OrderV2 de(Order o) {
            return new OrderV2(o.id(), o.status(), MoneyJson.de(o.total()));
        }
    }

    public static void main(String[] args) {
        var pedido = new Order(881L, "AGUARDANDO_PAGAMENTO",
                new Money(new BigDecimal("270.00"),
                        Currency.getInstance("BRL")));
        System.out.println("/v1/orders/881 -> " + OrderV1.de(pedido));
        System.out.println("/v2/orders/881 -> " + OrderV2.de(pedido));
    }
}
