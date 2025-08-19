package src;

// Estratégia concreta: Pagamento com Cartão de Crédito
public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("Pagando R$%.2f com Cartão de Crédito.\n", amount);
    }
}