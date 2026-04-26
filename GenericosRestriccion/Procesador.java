package GenericosRestriccion;

public class Procesador<T extends Procesable> {

    public void ejecutar(T elemento) {
        System.out.println("Iniciando procesamiento...");
        elemento.procesar();
        System.out.println("Procesamiento finalizado.");
    }
}
