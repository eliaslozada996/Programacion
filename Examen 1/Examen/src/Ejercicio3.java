import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        float p1, p2, p3, p4, examen, trabajo, notaFinal;

        System.out.println("Calificaciones");
        System.out.print("Parcial 1: ");
        p1 = teclado.nextFloat();
        System.out.print("Parcial 2: ");
        p2 = teclado.nextFloat();
        System.out.print("Parcial 3: ");
        p3 = teclado.nextFloat();
        System.out.print("Parcial 4: ");
        p4 = teclado.nextFloat();
        System.out.print("Examen final: ");
        examen = teclado.nextFloat();
        System.out.print("Trabajo final: ");
        trabajo = teclado.nextFloat();


        notaFinal = (p1 + p2 + p3 + p4) * 0.15f + (examen * 0.30f) + (trabajo * 0.10f);

        System.out.println("\nNota final: " + notaFinal);


        if (notaFinal >= 70) {
            System.out.println("Clasificación: Aprueba ");
        } else if (notaFinal >= 60) {
            System.out.println("Clasificación: Remedial ");
        } else {
            System.out.println("Clasificación: Reprueba ");
        }

        teclado.close();
    }
}
