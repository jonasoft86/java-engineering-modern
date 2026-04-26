package ProgramacionFuncional.Calculadora;

public class Calculadora {   
           
    public void ejecutarOperacion(Operacion operacion, int a, int b) {
        int resultado = operacion.calcular(a, b);
        System.out.println("El resultado es: " + resultado);
    }
    public static void main(String[] args) {                

        Calculadora calculadora = new Calculadora();
        calculadora.ejecutarOperacion((a, b) -> a + b, 5, 3); // Suma
        calculadora.ejecutarOperacion((a, b) -> a - b, 5, 3); // Resta
        calculadora.ejecutarOperacion((a, b) -> a * b, 5, 3); // Multiplicación
        calculadora.ejecutarOperacion((a, b) -> a / b, 5, 3); // División
    }             
}
