package ProgramacionFuncional.PipelineFuncional;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
        public static void main(String[] args) {                

        Supplier<Viaje> generarViaje = () ->
                new Viaje("Jonathan", 10, 5.0);

        Function<Viaje, Viaje> asignarConductor = v -> {
            v.conductor = "Driver-42";
            return v;
        };

        Function<Viaje, Viaje> calcularPrecio = v -> {
            double surge = 1.5;
            v.precioBase = v.precioBase * v.distanciaKm * surge;
            return v;
        };

        Predicate<Viaje> valido = v ->
                !v.usuario.isEmpty()
                && v.distanciaKm < 50
                && v.precioBase < 500;
            
       // 🚀 PIPELINE EJECUCIÓN

        Viaje viaje = generarViaje.get();

        Viaje procesado = asignarConductor
                .andThen(calcularPrecio)
                .apply(viaje);

        boolean aceptado = valido.test(procesado);

        System.out.println("Usuario: " + procesado.usuario);
        System.out.println("Conductor: " + procesado.conductor);
        System.out.println("Distancia: " + procesado.distanciaKm);
        System.out.println("Precio: " + procesado.precioBase);
        System.out.println("¿Aceptado?: " + aceptado);
    } 
}
