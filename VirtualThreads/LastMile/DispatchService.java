package VirtualThreads.LastMile;

public class DispatchService {

    private final DriverService driverService = new DriverService();
    private final RoutingEngine routingEngine = new RoutingEngine();

    public DispatchResult dispatch(Order order) {
        String route = routingEngine.calculateRoute(order.getLat(), order.getLon());
        String driver = driverService.assignDriver(order.getLat(), order.getLon());

        System.out.println("Dispatch listo: " + order.getId());
        return new DispatchResult(route, driver);
    }
}