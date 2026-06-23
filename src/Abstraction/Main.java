package Abstraction;

public class Main {

    public static void main(String[] args) {

        Animal perro = new Perro();

        System.out.println("=== Animal ===");
        perro.hacerSonido();

        Rectangulo r = new Rectangulo(5, 4);

        System.out.println("\n=== Figura ===");
        System.out.println(r.calcularArea());
    }
}
