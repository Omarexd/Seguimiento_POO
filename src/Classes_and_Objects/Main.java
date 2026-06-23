package Classes_and_Objects;

public class Main {

    public static void main(String[] args) {

        Persona p = new Persona();
        p.nombre = "Omar";
        p.edad = 20;

        System.out.println("=== Persona ===");
        System.out.println(p.nombre);
        System.out.println(p.edad);

        Vehiculo v = new Vehiculo();
        v.marca = "Toyota";
        v.modelo = "Corolla";

        System.out.println("\n=== Vehiculo ===");
        System.out.println(v.marca);
        System.out.println(v.modelo);
    }
}
