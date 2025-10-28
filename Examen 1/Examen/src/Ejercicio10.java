import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la meta de ahorro: ");
        int meta = teclado.nextInt();

        System.out.print("Ingrese la tasa anual (%) : ");
        int tasa_anual = teclado.nextInt();

        System.out.print("Ingrese el numero de meses: ");
        int meses = teclado.nextInt();


        int tasamensual = tasa_anual / 12;


        int ahorromensual = meta * tasamensual / 100;

        System.out.println("Ahorro mensual aproximado: " + ahorromensual);

        teclado.close();
    }
}
