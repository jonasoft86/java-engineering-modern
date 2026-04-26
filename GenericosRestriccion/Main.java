package GenericosRestriccion;

public class Main {   
           
    public static void main(String[] args) {                

        Procesador<Pedido> procesadorPedido = new Procesador<>();
        procesadorPedido.ejecutar(new Pedido("Laptop"));

        Procesador<Factura> procesadorFactura = new Procesador<>();
        procesadorFactura.ejecutar(new Factura());
    }             
}