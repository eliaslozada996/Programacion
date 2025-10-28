import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Usted es  hombre/mujer: ");
        String sexo = teclado.next();

        System.out.print("Peso (kg): ");
        int peso = teclado.nextInt();

        System.out.print("Altura (cm): ");
        int altura = teclado.nextInt();

        System.out.print("Edad: ");
        int edad = teclado.nextInt();

        System.out.print("Factor de actividad (%): ");
        int factor = teclado.nextInt();

        int mb;

        if (sexo.equalsIgnoreCase("hombre")) {
            mb = 10 * peso + 625 * altura / 100 - 5 * edad + 5;
        } else {
            mb = 10 * peso + 625 * altura / 100 - 5 * edad - 161;
        }

        int calorias = mb * factor / 100;

        System.out.println("Metabolismo basal: " + mb);
        System.out.println("Calorias necesarias: " + calorias);

        teclado.close();
    }
}
