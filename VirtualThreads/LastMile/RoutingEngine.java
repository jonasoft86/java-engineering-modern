package VirtualThreads.LastMile;

public class RoutingEngine {

    public String calculateRoute(double lat, double lon) {
        simulateDelay();
        return "ROUTE_OPTIMIZED";
    }

    private void simulateDelay() {
        try { Thread.sleep(250); } catch (InterruptedException ignored) {}
    }
}
