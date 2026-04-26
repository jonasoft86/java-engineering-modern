package Genericos;

public class Main {   
           
    public static void main(String[] args) {                

        Caja<Integer> cajaEntero = new Caja<>(5);
        System.out.println("El doble de 5 es: " + cajaEntero.doble());
    }             
}