import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Factura");
        String p1 = ("1x Bateria " );
        String p2 = ("1x Cargador ");
        String p3 = ("1x Cable");
        String p4 = ("1x Sensor");
        String p5 = ("1x Mica");

        float precio1 = 9;
        float precio2 = 7;
        float precio3 = 3;
        float precio4= 2;
        float precio5 = 5;

        //Cantidades
        int p11 = 1;
        int p22 = 1;
        int p33 = 1;
        int p44 = 1;
        int p55 = 1;
        float subtotal = (precio1 * p11) + (precio2 * p22) + (precio3 * p33) + (precio4 * p44) + (precio5 * p55);
        float Iva = (subtotal * 0.12F);
        float total = subtotal + Iva;
        float descuento = total * 0.10F;
        float totalfinal = (total - descuento);
        System.out.println("1x " + p1 + "  $" + precio1);
        System.out.println("1x " + p2 + "  $" + precio2);
        System.out.println("1x " + p3 + "  $" + precio3);
        System.out.println("1x " + p4 + "  $" + precio4);
        System.out.println("1x " + p5 + "  $" + precio5);

        System.out.println("Subtotal:  $" + subtotal);
        System.out.println("IVA 12%:  $" + Iva);
        System.out.println("Total:  $" + total);
        System.out.println("Descuento 10%:  $" + descuento);
        System.out.println("Total final: $" + totalfinal);










    }
}
