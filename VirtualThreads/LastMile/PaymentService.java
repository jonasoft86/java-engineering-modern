package VirtualThreads.LastMile;

public class PaymentService {

    public boolean processPayment(Order order) {
        simulateDelay();
        System.out.println("Pago procesado para " + order.getId());
        return true;
    }

    private void simulateDelay() {
        try { Thread.sleep(300); } catch (InterruptedException ignored) {}
    }
}