
package Hamburguesas;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author ICA
 */
public class PruebaHamburguesas {
    public static void main(String[] args) {
        System.out.println("Tiempos para cada caso:");
        System.out.printf("%-8s %-15s %-15s %-15s%n", "datos", "RecursivoSinMemo (s)", "RecursivoConMemo (s)", "Iterativo (s)");

        double sumaTiempoI=0, sumaTiempoB=0, sumaTiempoE=0;
            long inicioSinMemo = System.nanoTime();
            
            try (Scanner sc = new Scanner(new File("hamburguesas.txt"))) {
            while (sc.hasNextInt()) {
                int m = sc.nextInt();
                int n = sc.nextInt();
                int t = sc.nextInt();
                RecursivoSinMemo r = new RecursivoSinMemo(m, n, t);
                r.calcular();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
        }
            long finInserta = System.nanoTime();
            double tiempoInserta = (finInserta - inicioSinMemov) / 1_000_000_000.0;
            sumaTiempoI=sumaTiempoI+tiempoInserta;

            //Busca
            long inicioBusca = System.nanoTime();
            for (int i = 0; i < n / 2; i++) { // buscamos n/2 pacientes
                String nombre = nombres[rand.nextInt(nombres.length)];
                String padecimiento = padecimientos[rand.nextInt(padecimientos.length)];
                hospital.Search(nombre, padecimiento);
            }
            long finBusca = System.nanoTime();
            double tiempoBusca = (finBusca - inicioBusca) / 1_000_000_000.0;
            sumaTiempoB=sumaTiempoB+tiempoBusca;

            //Borra
            long inicioBorra = System.nanoTime();
            for (int i = 0; i < n / 2; i++) { // borramos la mitad aprox
                String nombre = nombres[rand.nextInt(nombres.length)];
                String padecimiento = padecimientos[rand.nextInt(padecimientos.length)];
                hospital.Delete(nombre, padecimiento);
            }
            long finBorra = System.nanoTime();
            double tiempoBorra = (finBorra - inicioBorra) / 1_000_000_000.0;
            sumaTiempoE=sumaTiempoE+tiempoBorra;

            //Imrpimimos resultado
            System.out.printf("%-8d %-15.6f %-15.6f %-15.6f%n",
                              n, sumaTiempoI, sumaTiempoB, sumaTiempoE);
        }

}