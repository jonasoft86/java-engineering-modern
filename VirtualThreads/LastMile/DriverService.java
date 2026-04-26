package VirtualThreads.LastMile;

public class DriverService {

    public String assignDriver(double lat, double lon) {
        simulateDelay();
        return "driver-" + Math.round(Math.random() * 100);
    }

    private void simulateDelay() {
        try { Thread.sleep(150); } catch (InterruptedException ignored) {}
    }
}