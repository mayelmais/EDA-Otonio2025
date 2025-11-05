package DEdicion;

/**
 *
 * @author ICA
 */

import java.io.*;
import java.util.Scanner;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== COMPARADOR DE TEXTOS: DISTANCIA DE EDICION ===");
        System.out.print("Ingrese el nombre del primer archivo (A): ");
        String archivoA = scanner.nextLine().trim();

        System.out.print("Ingrese el nombre del segundo archivo (B): ");
        String archivoB = scanner.nextLine().trim();

        try {
            String textoA = leerArchivo(archivoA);
            String textoB = leerArchivo(archivoB);

            System.out.println("\nLongitud de A: " + textoA.length() + " caracteres");
            System.out.println("Longitud de B: " + textoB.length() + " caracteres");

            System.out.println("\n--- Version Recursiva ---");
            ejecutarConTiempo("Recursiva", () -> DistanciaEdicionRecursiva.distancia(textoA, textoB));

            System.out.println("\n--- Version Memoizada ---");
            ejecutarConTiempo("Memoizada", () -> DistanciaEdicionMemoizada.distancia(textoA, textoB));

            System.out.println("\n--- Version Iterativa (Programacion Dinamica) ---");
            ejecutarConTiempo("Iterativa", () -> DistanciaEdicionIterativa.distancia(textoA, textoB));

        } catch (IOException e) {
            System.out.println("Error al leer los archivos: " + e.getMessage());
        }

        scanner.close();
    }

    private static String leerArchivo(String nombreArchivo) throws IOException {
        File file = new File(nombreArchivo + ".txt");
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
        StringBuilder sb = new StringBuilder();
        String linea;
        while ((linea = br.readLine()) != null) {
            sb.append(linea).append("\n");
        }
        br.close();
        return sb.toString();
    }

    private static void ejecutarConTiempo(String nombre, DistanciaOperacion operacion) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> future = executor.submit(() -> {
            long inicio = System.nanoTime();
            int resultado = operacion.calcular();
            long fin = System.nanoTime();
            double milisegundos = (fin - inicio) / 1_000_000.0;
            System.out.printf("Distancia: %d%n", resultado);
            System.out.printf("Tiempo: %.3f ms (%.6f s)%n", milisegundos, milisegundos / 1000.0);
            return resultado;
        });

        try {
            future.get(10, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            System.out.println("Tiempo limite para resolver el problema excedido (>10s)");
            future.cancel(true);
        } catch (StackOverflowError e) {
            System.out.println("Error: la versión recursiva sin memoización no puede manejar textos grandes.");
        } catch (Exception e) {
            System.out.println("Error en la ejecucion: " + e.getMessage());
        } finally {
            executor.shutdownNow();
        }
    }

    @FunctionalInterface
    interface DistanciaOperacion {
        int calcular();
    }
}
