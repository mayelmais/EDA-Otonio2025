package Hash;


import java.util.*;
import java.util.Random;

public class PruebaLabHash {
    
    // Método para generar los números aleatorios
    private static String generarNumerosAleatorios() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 10; i++) {
            // Generamos un número aleatorio entre 1 y 10,000,000
            int numero = rand.nextInt(10_000_000) + 1;
            
            // Añadimos el número a la cadena con un espacio (o un tabulador si prefieres)
            sb.append(numero);
            if (i < 9) {
                sb.append("\t");  // Agrega un tabulador entre los números
                // sb.append(" "); // Si prefieres un espacio, descomenta esta línea en lugar de \t
            }
        }
        
        return sb.toString();
    }

    
    public static void main(String[] args) {
        int[] tamaños = {10, 50, 100, 500, 1000, 5000, 10000, 50000}; // distintos tamaños de prueba
        System.out.println("Tiempos de inserta y busca identicos");
            System.out.printf("%-8s %-15s %-15s%n", "n", "Insercion (s)", "Busqueda (s)");
        

        double sumaTiempoI=0, sumaTiempoB=0;
        for (int n : tamaños) {
            TablaHash laboratorio = new TablaHash();

            //Inserta
            long inicioInserta = System.nanoTime();
            
            for (int i = 1; i <= n; i++) {
                String lab = generarNumerosAleatorios();
                laboratorio.agregarPaciente(i, lab);
            }
            long finInserta = System.nanoTime();
            double tiempoInserta = (finInserta - inicioInserta) / 1_000_000_000.0;
            sumaTiempoI=sumaTiempoI+tiempoInserta;

            //Busca
            long inicioBusca = System.nanoTime();
            for (int i = 0; i < n / 2; i++) { // buscamos n/2 pacientes
                String lab = generarNumerosAleatorios();
                laboratorio.cuentaPacientesSimilares(lab);
            }
            long finBusca = System.nanoTime();
            double tiempoBusca = (finBusca - inicioBusca) / 1_000_000_000.0;
            sumaTiempoB=sumaTiempoB+tiempoBusca;

            //Imrpimimos resultado
            
            System.out.printf("%-8d %-15.6f %-15.6f%n",
                              n, sumaTiempoI, sumaTiempoB);
        }

        //Hacemos una simulacion de altas y busquedas de identicos, de 10,000 pacientes
        System.out.println("\nSimulacion de altas de estudios de laboratorio");
        ArregloLineal laboratorio1 = new ArregloLineal();

        for (int i = 1; i < 10000; i++) {
            String lab = generarNumerosAleatorios();
            laboratorio1.altaPaciente(i, lab);
        }
        
        for (int i = 1; i < 10000; i++) {
            String lab = generarNumerosAleatorios();
            int m=laboratorio1.cuentaIndeticos(lab);
            if(m>1)
                System.out.print("Hay "+m+" pacientes identicos");
            else
                System.out.print("No hay pacientes identicos");
            System.out.print(" con los resultados: "+lab+"\n");
        }

        System.out.println("\nPacientes con estudios de laboratorio: " + laboratorio1.cuentaPacientes());
        System.out.println(laboratorio1);
    }
}