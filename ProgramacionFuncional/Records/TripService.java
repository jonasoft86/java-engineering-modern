package ProgramacionFuncional.Records;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import ProgramacionFuncional.Records.Models.Driver;
import ProgramacionFuncional.Records.Models.Trip;
import ProgramacionFuncional.Records.Models.TripRequest;

public class TripService {

    public static Optional<Trip> requestTrip(
            TripRequest request,
            List<Driver> drivers
    ) {

        Optional<Driver> driverOpt =
                MatchingEngine.findNearestDriver(request.passenger(), drivers);

        if (driverOpt.isEmpty()) {
            return Optional.empty();
        }

        Driver driver = driverOpt.get();

        double price = PricingService.calculatePrice(
                request.passenger().lat(),
                request.passenger().lon(),
                request.destinoLat(),
                request.destinoLon()
        );

        Trip trip = new Trip(
                UUID.randomUUID().toString(),
                driver,
                request.passenger(),
                request.passenger().lat(),
                request.passenger().lon(),
                request.destinoLat(),
                request.destinoLon(),
                price
        );

        return Optional.of(trip);
    }
}