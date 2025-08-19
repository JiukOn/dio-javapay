package src;

// Estratégia concreta: Pagamento com PayPal
public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("Pagando R$%.2f com PayPal.\n", amount);
    }
}