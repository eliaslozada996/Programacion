import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Calculadora de nómina con impuestos: ");
        float horas = teclado.nextFloat();

        System.out.print("Ingrese el precio por hora: ");
        float precioHora = teclado.nextFloat();

        float horasNormales = Math.min(horas, 40);
        float horasExtra = Math.max(horas - 40, 0);
        float salarioBruto = (horasNormales * precioHora) + (horasExtra * precioHora * 1.5f);

        // Deducciones
        float seguro = salarioBruto * 0.12f;
        float impuestos = salarioBruto * 0.15f;
        float liquido = salarioBruto - seguro - impuestos;


        System.out.println("\nnómina");
        System.out.printf("Horas normales: %.2f%n", horasNormales);
        System.out.printf("Horas extra: %.2f%n", horasExtra);
        System.out.printf("Salario bruto: $%.2f%n", salarioBruto);
        System.out.printf("Seguro (12%%): $%.2f%n", seguro);
        System.out.printf("Impuestos (15%%): $%.2f%n", impuestos);
        System.out.printf("Salario líquido: $%.2f%n", liquido);

    }
}
