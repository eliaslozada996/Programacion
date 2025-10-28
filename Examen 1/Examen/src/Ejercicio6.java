import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sueldoBase = 800;
        System.out.print("Ingrese el total de ventas: ");
        int ventas = sc.nextInt();

        int comision;

        if (ventas <= 5000) {
            comision = ventas * 5 / 100;
        } else if (ventas <= 10000) {
            comision = ventas * 8 / 100;
        } else {
            comision = ventas * 12 / 100;
        }

        int sueldoTotal = sueldoBase + comision;

        System.out.println("Comision: " + comision);
        System.out.println("Sueldo total: " + sueldoTotal);

        sc.close();
    }
}
