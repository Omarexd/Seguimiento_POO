package Attributes_and_Methods;

public class Main {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        System.out.println("=== Calculadora ===");
        System.out.println(calc.sumar(10, 5));

        Estudiante e = new Estudiante();
        e.nombre = "Juan";
        e.nota = 75;

        System.out.println("\n=== Estudiante ===");
        e.mostrarResultado();
    }
}
