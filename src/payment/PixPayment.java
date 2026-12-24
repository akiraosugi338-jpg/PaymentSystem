package payment;

import java.math.BigDecimal;

public class PixPayment implements PaymentStrategy{
    @Override
    public boolean pagar(BigDecimal valor) {
        int resultado = valor.compareTo(new BigDecimal("0"));
        if (resultado >= 1) return true;
        else return false;
    }
}
