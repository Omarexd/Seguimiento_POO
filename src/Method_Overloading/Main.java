package Method_Overloading;

public class Main {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        System.out.println(calc.sumar(5, 3));
        System.out.println(calc.sumar(5, 3, 2));
        System.out.println(calc.sumar(5.5, 2.5));
    }
}
