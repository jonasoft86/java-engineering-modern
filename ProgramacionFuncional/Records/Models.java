package ProgramacionFuncional.Records;

public class Models {
    public record Driver(
    String id,
    String nombre,
    double lat,
    double lon,
    boolean disponible
) {}

    public record Passenger(
    String id,
    String nombre,
    double lat,
    double lon
) {}

    public record TripRequest(
    String id,
    Passenger passenger,
    double destinoLat,
    double destinoLon
) {}

    public record Trip(
    String id,
    Driver driver,
    Passenger passenger,
    double origenLat,
    double origenLon,
    double destinoLat,
    double destinoLon,
    double precio
) {}
}
