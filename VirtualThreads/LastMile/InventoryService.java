package VirtualThreads.LastMile;

public class InventoryService {

    public boolean reserve(Order order) {
        simulateDelay();
        System.out.println("Inventory reservado para " + order.getId());
        return true;
    }

    private void simulateDelay() {
        try { Thread.sleep(200); } catch (InterruptedException ignored) {}
    }
}
