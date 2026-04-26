package VirtualThreads.LastMile;

public class Order {
    private final String id;
    private OrderStatus status;
    private final String address;
    private final double lat;
    private final double lon;

    public Order(String id, String address, double lat, double lon) {
        this.id = id;
        this.address = address;
        this.lat = lat;
        this.lon = lon;
        this.status = OrderStatus.CREATED;
    }

    public synchronized void updateStatus(OrderStatus status) {
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public synchronized OrderStatus getStatus() {
        return status;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

}
