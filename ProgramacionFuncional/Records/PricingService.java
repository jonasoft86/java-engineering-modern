package ProgramacionFuncional.Records;

public class PricingService {

    private static final double BASE_FARE = 1000;
    private static final double PRICE_PER_KM = 500;

    public static double calculatePrice(
            double origenLat, double origenLon,
            double destinoLat, double destinoLon
    ) {
        double distancia = GeoUtils.distance(origenLat, origenLon, destinoLat, destinoLon);
        return BASE_FARE + (distancia * PRICE_PER_KM);
    }
}
