package Interfaces;

public class Main {

    public static void main(String[] args) {

        Volador avion = new Avion();

        System.out.println("=== Volador ===");
        avion.volar();

        Pagable pago = new TarjetaCredito();

        System.out.println("\n=== Pagable ===");
        pago.realizarPago();
    }
}
