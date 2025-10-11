/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hamburguesas;

/**
 *
 * @author HP
 */
import java.io.*;
import java.util.*;

public class MedidorTiempo {

    public static void main(String[] args) {
        int[] tiempos = {10, 100, 1000, 10000}; // si quieres sobreescribir el archivo, puedes usar esto
        System.out.println("Tiempos de ejecución de las versiones de Homero Simpson");
        System.out.printf("%-8s %-8s %-8s %-20s %-20s %-20s %-20s%n",
                "m", "n", "t", "RecursivoSinMemo (s)", "RecursivoConMemo (s)", "IterativoDP (s)", "IterativoDPSinFill (s)");

        try (Scanner sc = new Scanner(new File("hamburguesas.txt"))) {
            double sumaRSM = 0, sumaRCM = 0, sumaIDP = 0, sumaIDPSF = 0;

            while (sc.hasNextInt()) {
                int m = sc.nextInt();
                int n = sc.nextInt();
                int t = sc.nextInt();

                // ===== Recursivo sin memoización =====
                long inicioRSM = System.nanoTime();
                new RecursivoSinMemo(m, n, t).calcular();
                long finRSM = System.nanoTime();
                double tiempoRSM = (finRSM - inicioRSM) / 1_000_000_000.0;
                sumaRSM += tiempoRSM;

                // ===== Recursivo con memoización =====
                long inicioRCM = System.nanoTime();
                new RecursivoConMemo(m, n, t).calcular();
                long finRCM = System.nanoTime();
                double tiempoRCM = (finRCM - inicioRCM) / 1_000_000_000.0;
                sumaRCM += tiempoRCM;

                // ===== Iterativo DP =====
                long inicioIDP = System.nanoTime();
                new IterativoDP(m, n, t).calcular();
                long finIDP = System.nanoTime();
                double tiempoIDP = (finIDP - inicioIDP) / 1_000_000_000.0;
                sumaIDP += tiempoIDP;

                // ===== Iterativo sin fill =====
                long inicioIDPSF = System.nanoTime();
                new IterativoDP(m, n, t).calcular();
                long finIDPSF = System.nanoTime();
                double tiempoIDPSF = (finIDPSF - inicioIDPSF) / 1_000_000_000.0;
                sumaIDPSF += tiempoIDPSF;

                // ===== Imprimir resultados individuales =====
                System.out.printf("%-8d %-8d %-8d %-20.6f %-20.6f %-20.6f %-20.6f%n",
                        m, n, t, tiempoRSM, tiempoRCM, tiempoIDP, tiempoIDPSF);
            }

            // ===== Totales acumulados =====
            System.out.println("-----------------------------------------------------------------------------------------");
            System.out.printf("%-8s %-8s %-8s %-20.6f %-20.6f %-20.6f %-20.6f%n",
                    "-", "-", "-", sumaRSM, sumaRCM, sumaIDP, sumaIDPSF);

        } catch (FileNotFoundException e) {
            System.out.println("Archivo problemas.txt no encontrado.");
        }
    }
}

