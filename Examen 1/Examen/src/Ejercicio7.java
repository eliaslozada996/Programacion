import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el stock actual: ");
        int stock = teclado.nextInt();

        System.out.print("Ingrese el stock minimo: ");
        int minimo = teclado.nextInt();

        System.out.print("Ingrese el precio de compra : ");
        int precio = teclado.nextInt();

        int deficit = minimo - stock;

        if (deficit > 0) {
            int unidadesComprar = (minimo * 3 / 2) - stock; // minimo * 1.5 usando enteros
            int costoReposicion = unidadesComprar * precio;

            System.out.println("Unidades a comprar: " + unidadesComprar);
            System.out.println("Costo de reposicion: $" + costoReposicion);
        } else {
            System.out.println("No es necesario comprar unidades");
        }

        teclado.close();
    }
}
