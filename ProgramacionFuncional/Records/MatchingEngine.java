package ProgramacionFuncional.Records;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import ProgramacionFuncional.Records.Models.Driver;
import ProgramacionFuncional.Records.Models.Passenger;

public class MatchingEngine {

    public static Optional<Driver> findNearestDriver(
            Passenger passenger,
            List<Driver> drivers
    ) {
        return drivers.stream()
                .filter(Driver::disponible)
                .min(Comparator.comparingDouble(d ->
                        GeoUtils.distance(
                                passenger.lat(), passenger.lon(),
                                d.lat(), d.lon()
                        )
                ));
    }
}