package Attributes_and_Methods;

public class Estudiante {

    String nombre;
    double nota;

    public void mostrarResultado() {

        if (nota >= 61) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }
}
