package Encapsulation;

public class Main {

    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.depositar(500);

        System.out.println("=== Cuenta Bancaria ===");
        System.out.println(cuenta.getSaldo());

        Alumno alumno = new Alumno();
        alumno.setNota(85);

        System.out.println("\n=== Alumno ===");
        System.out.println(alumno.getNota());
    }
}
