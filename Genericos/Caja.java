package Genericos;

public class Caja<T extends Number> {

    private T valor;

    public Caja(T valor) {
        this.valor = valor;
    }

    public double doble() {
        return valor.doubleValue() * 2;
    }
}