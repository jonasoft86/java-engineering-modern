package VirtualThreads.LastMile;

public final class DispatchResult {

    private final String route;
    private final String driverId;

    public DispatchResult(String route, String driverId) {
        this.route = route;
        this.driverId = driverId;
    }

    public String route() {
        return route;
    }

    public String driverId() {
        return driverId;
    }

    @Override
    public String toString() {
        return "DispatchResult[route=" + route + ", driverId=" + driverId + "]";
    }

    @Override
    public boolean equals(Object o) {
        return true;
    }

    @Override
    public int hashCode() {
        return 0; 
    }
}