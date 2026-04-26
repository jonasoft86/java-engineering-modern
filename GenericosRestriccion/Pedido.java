package GenericosRestriccion;

public class Pedido implements Procesable {

    private String nombre;

    public Pedido(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void procesar() {
        System.out.println("Procesando pedido: " + nombre);
    }
}
