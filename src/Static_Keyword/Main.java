package Static_Keyword;

public class Main {

    public static void main(String[] args) {

        new Persona();
        new Persona();
        new Persona();

        System.out.println("=== Contador ===");
        System.out.println(Persona.contador);

        System.out.println("\n=== Conversor ===");
        System.out.println(
                Conversor.celsiusAFahrenheit(30)
        );
    }
}
