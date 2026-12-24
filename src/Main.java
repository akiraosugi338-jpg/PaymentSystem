import facade.PaymentFacade;
import manager.PaymentManager;
import payment.BoletoPayment;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        var manager = PaymentManager.getInstance();
        System.out.println(manager.processarPagamento(new BigDecimal("100.00")));
        var operacao = new PaymentFacade();
        System.out.println(operacao.pagar(new BoletoPayment(),new BigDecimal("100.00")));
    }
}
