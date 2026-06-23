package Interfaces;

public class TarjetaCredito implements Pagable {

    @Override
    public void realizarPago() {
        System.out.println("Pago realizado con tarjeta");
    }
}