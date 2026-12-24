package facade;

import manager.PaymentManager;
import payment.PaymentStrategy;

import java.math.BigDecimal;

public class PaymentFacade {
    private final PaymentManager manager = PaymentManager.getInstance();
    public boolean pagar(PaymentStrategy forma, BigDecimal valor){
        manager.setStrategy(forma);
        return manager.processarPagamento(valor);


    }
}
