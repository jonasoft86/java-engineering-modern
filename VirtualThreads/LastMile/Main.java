package VirtualThreads.LastMile;

public class Main {
    public static void main(String[] args) {  
        OrderOrchestrator orchestrator = new OrderOrchestrator();

        for (int i = 0; i < 10; i++) {
            Order order = new Order(
                "ORD-" + i,
                "Santiago Centro",
                -33.45,
                -70.66
            );

            orchestrator.processOrder(order);
        }
    }
}
