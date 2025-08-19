package src;

// Classe de Contexto (Padrão Strategy) e Singleton
public class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    // Campo estático e privado para a única instância (Singleton)
    private static final PaymentProcessor INSTANCE = new PaymentProcessor();

    // Construtor privado para evitar instanciação externa
    private PaymentProcessor() {}

    // Método público estático para obter a instância (Singleton)
    public static PaymentProcessor getInstance() {
        return INSTANCE;
    }

    // Método para definir a estratégia
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    // Método que delega o pagamento à estratégia atual
    public void processPayment(double amount) {
        if (paymentStrategy == null) {
            System.err.println("Nenhuma estratégia de pagamento foi definida.");
            return;
        }
        paymentStrategy.pay(amount);
    }
}