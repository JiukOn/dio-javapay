package src;

// Classe cliente para demonstrar o uso dos padrões
public class Main {
    public static void main(String[] args) {
        // Obtendo a única instância do PaymentProcessor (Singleton)
        PaymentProcessor processor = PaymentProcessor.getInstance();

        // Demonstrando o Padrão Strategy
        System.out.println("--- Processando Pagamento com Cartão de Crédito ---");
        processor.setPaymentStrategy(new CreditCardPayment());
        processor.processPayment(150.75);

        System.out.println("\n--- Processando Pagamento com PayPal ---");
        processor.setPaymentStrategy(new PayPalPayment());
        processor.processPayment(25.50);

        System.out.println("\n--- Processando Pagamento com Boleto ---");
        processor.setPaymentStrategy(new BoletoPayment());
        processor.processPayment(500.00);
    }
}