import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        float ingreso, alimentacion, vivienda, transporte, educacion, ocio, ahorros;

        System.out.println("Presupuesto Familiar Mensual ");
        System.out.print("Ingrese su ingreso mensual: ");
        ingreso = teclado.nextFloat();

        alimentacion = ingreso * 0.25f;
        vivienda = ingreso * 0.30f;
        transporte = ingreso * 0.15f;
        educacion = ingreso * 0.10f;
        ocio = ingreso * 0.05f;
        ahorros = ingreso - (alimentacion + vivienda + transporte + educacion + ocio);

        System.out.println("\n--- Distribución del Presupuesto ---");
        System.out.println("Alimentación: $" + alimentacion);
        System.out.println("Vivienda: $" + vivienda);
        System.out.println("Transporte: $" + transporte);
        System.out.println("Educación: $" + educacion);
        System.out.println("Ocio: $" + ocio);
        System.out.println("Ahorros: $" + ahorros);

        teclado.close();
    }
}

