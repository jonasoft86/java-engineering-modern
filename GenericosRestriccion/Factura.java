package GenericosRestriccion;

public class Factura implements Procesable {

    @Override
    public void procesar() {
        System.out.println("Procesando factura...");
    }
}