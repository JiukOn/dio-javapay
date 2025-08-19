package src;

// Estratégia concreta: Pagamento com Boleto
public class BoletoPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("Pagando R$%.2f com Boleto.\n", amount);
    }
}