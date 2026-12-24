package payment;

import java.math.BigDecimal;

public interface PaymentStrategy {
    boolean pagar(BigDecimal valor);
}
