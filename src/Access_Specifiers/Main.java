package Access_Specifiers;

public class Main {

    public static void main(String[] args) {

        Empleado e = new Empleado();
        e.setNombre("Carlos");

        System.out.println("=== Empleado ===");
        System.out.println(e.getNombre());

        Producto p = new Producto();
        p.setPrecio(150);

        System.out.println("\n=== Producto ===");
        System.out.println(p.getPrecio());
    }
}