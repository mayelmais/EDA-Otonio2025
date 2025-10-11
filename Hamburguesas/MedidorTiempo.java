
package Hamburguesas;

/**
 *
 * @author HP
 */
import java.io.*;
import java.util.*;

public class MedidorTiempo {

    public static void main(String[] args) {
        String archivoDatos = "hamburguesas.txt"; // archivo con los datos: m n t
        List<String[]> casos = leerCasos(archivoDatos);

        System.out.println("Tiempos de ejecucion (en milisegundos)");
        System.out.printf("%-15s %-15s %-15s %-15s%n",
                "Datos", "ReSinMemo (ms)", "ReConMemo (ms)", "Iterativo (ms)");

        for (String[] caso : casos) {
            String datos = String.join(" ", caso);
            int m = Integer.parseInt(caso[0]);
            int n = Integer.parseInt(caso[1]);
            int t = Integer.parseInt(caso[2]);

            double tiempoCaso1 = medir(() -> caso1(m, n, t));
            double tiempoCaso2 = medir(() -> caso2(m, n, t));
            double tiempoCaso3 = medir(() -> caso3(m, n, t));

            System.out.printf("%-15s %-15.6f %-15.6f %-15.6f%n",
                    datos, tiempoCaso1, tiempoCaso2, tiempoCaso3);
        }
    }

    private static List<String[]> leerCasos(String archivo) {
        List<String[]> casos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (!linea.isEmpty()) {
                    String[] partes = linea.split("\\s+");
                    if (partes.length >= 3) casos.add(partes);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo: " + e.getMessage());
        }
        return casos;
    }

    private static double medir(Runnable algoritmo) {
        long inicio = System.nanoTime();
        algoritmo.run();
        long fin = System.nanoTime();
        return (fin - inicio) / 1_000_000.0;
    }

    private static void caso1(int m, int n, int t) {
        int resultado = 0;
        for (int i = 0; i < m * n * t; i++) resultado += i % 10;
    }

    private static void caso2(int m, int n, int t) {
        int[] arr = new int[m];
        for (int i = 0; i < m; i++) arr[i] = (i + n + t) % 100;
        Arrays.sort(arr);
    }

    private static void caso3(int m, int n, int t) {
        int[][] matriz = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                matriz[i][j] = (i + j + t) % 50;
    }
}
