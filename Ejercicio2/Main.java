package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        CalculadorImpuestos calculador = new CalculadorImpuestos();

        // Para Colombia
        System.out.println("El precio total con impuestos en Colombia es: " + calculador.calcularTotalConImpuesto(10000.0, "COLOMBIA"));

        // Para Argentina
        System.out.println("El precio total con impuestos en Argentina es: " + calculador.calcularTotalConImpuesto(20000.0, "ARGENTINA"));

        // Para Mexico
        System.out.println("El precio total con impuestos en México es: " + calculador.calcularTotalConImpuesto(35000.0, "MEXICO"));
    }
}
