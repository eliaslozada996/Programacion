import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Tipo de habitacion economica, ejecutiva o suite): ");
        String tipo = teclado.next();

        System.out.print("Numero de noches: ");
        int noches = teclado.nextInt();

        int costoNoche = 50;
        if (tipo.equalsIgnoreCase("ejecutiva")) costoNoche = 80;
        if (tipo.equalsIgnoreCase("suite")) costoNoche = 120;

        int costoBase = noches * costoNoche;
        int descuento = (noches > 5) ? costoBase * 10 / 100 : 0;
        int impuesto = costoBase * 8 / 100;
        int total = costoBase - descuento + impuesto;

        System.out.println("Costo base: $" + costoBase);
        System.out.println("Descuento: $" + descuento);
        System.out.println("Impuesto: $" + impuesto);
        System.out.println("Total a pagar: $" + total);

        teclado.close();
    }
}
