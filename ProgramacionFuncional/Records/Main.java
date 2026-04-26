package ProgramacionFuncional.Records;

import java.util.List;

import ProgramacionFuncional.Records.Models.Passenger;
import ProgramacionFuncional.Records.Models.TripRequest;
import ProgramacionFuncional.Records.Models.Driver;

public class Main {
        public static void main(String[] args) {                

           List<Driver> drivers = List.of(
                new Driver("D1", "Carlos", -33.45, -70.66, true),
                new Driver("D2", "Ana", -33.40, -70.60, true),
                new Driver("D3", "Luis", -33.50, -70.70, false)
        );

        Passenger passenger = new Passenger(
                "P1", "Juan", -33.44, -70.65
        );

        TripRequest request = new TripRequest(
                "R1",
                passenger,
                -33.41,
                -70.61
        );

        var tripOpt = TripService.requestTrip(request, drivers);

        tripOpt.ifPresentOrElse(
                trip -> System.out.println("Viaje creado: " + trip),
                () -> System.out.println("No hay conductores disponibles")
        );
    }  
}
