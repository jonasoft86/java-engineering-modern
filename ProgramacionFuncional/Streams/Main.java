package ProgramacionFuncional.Streams;

import java.util.*;
import java.util.stream.*;

public class Main {
     public static void main(String[] args) {   
        List<Driver> drivers = Arrays.asList(
            new Driver("Carlos", 0, 0, true),
            new Driver("Ana", 5, 5, true),
            new Driver("Luis", 2, 1, true),
            new Driver("Pedro", 10, 10, false)
        );

        double userX = 0;
        double userY = 1;

        // 🟢 1. STREAMS: filtrar conductores disponibles
        List<Driver> disponibles = drivers.stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());

        // 🟡 2. HEAP: construir ranking por distancia
        DriverHeap heap = new DriverHeap();

        disponibles.stream()
                .map(d -> new DriverNode(
                        d,
                        Geo.distance(userX, userY, d.getX(), d.getY())
                ))
                .forEach(heap::add);

        // 🔴 3. seleccionar mejor conductor
        DriverNode best = heap.pollBest();

        // 🚗 RESULTADO
        System.out.println("Cliente en (" + userX + "," + userY + ")");
        System.out.println("Driver asignado: " + best.driver.getName());
        System.out.println("Distancia: " + best.distance);
     }
}
