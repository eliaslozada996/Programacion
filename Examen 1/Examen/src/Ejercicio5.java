import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int arealadrillo = 3;  // 0.03 m² se multiplica por 100
        int mezclaporladrillo = 50; // 0.5 kg se multiplica por 100
        int costoladrillo = 75;     // 0.75 $ se multiplica por 100
        int costomezcla = 250;      // 2.50 $ se multiplica por 100

        System.out.print("Ingrese el alto de la pared en metros entero: ");
        int alto = teclado.nextInt();

        System.out.print("Ingrese el largo de la pared en metros entero: ");
        int largo = teclado.nextInt();

        int areaPared = alto * largo * 100;
        int ladrillosNecesarios = (areaPared + arealadrillo - 1) / arealadrillo; // ceil
        int mezclaNecesaria = ladrillosNecesarios * mezclaporladrillo / 100;
        int costoTotal = (ladrillosNecesarios * costoladrillo + mezclaNecesaria * costomezcla) / 100;

        System.out.println("Área de la pared: " + (areaPared / 100.0)  );
        System.out.println("Ladrillos necesarios: " + ladrillosNecesarios);
        System.out.println("Mezcla necesaria: " + mezclaNecesaria  );
        System.out.println("Costo total: $" + costoTotal);

        teclado.close();
    }
}
