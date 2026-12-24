package manager;

import payment.PaymentStrategy;

import java.math.BigDecimal;

public class PaymentManager {
    private PaymentManager() {
    }
    private PaymentStrategy strategy;
    private static PaymentManager instance = new PaymentManager();

    public PaymentStrategy getStrategy() {
        return strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public static PaymentManager getInstance(){
        return instance;

    }
    public boolean processarPagamento(BigDecimal valor){
        if (strategy == null) return false;
        else return strategy.pagar(valor);
    }
}
