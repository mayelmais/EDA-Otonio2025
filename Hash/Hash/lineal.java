package Hash;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.Random;

public class lineal {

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
                
            }
        }
        
        return sb.toString();
    }
    
    //Metodo para leer un archivo de texto.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Escribe el nombre del archivo (sin .txt): ");
        try{
            //Leer archivo de texto.
            String nombreArchivo = entrada.nextLine();
            File archivo = new File(nombreArchivo + ".txt");
            Scanner documento = new Scanner(archivo);
            
            double sumaTiempoI = 0, sumaTiempoB = 0;
            ArregloLineal arreglo = new ArregloLineal();
            int numeroDePacientes = documento.nextInt();
            documento.nextLine();
            
            //Inserta
            long inicioInserta = System.nanoTime();
            for (int i = 1; i <= numeroDePacientes; i ++){
                arreglo.altaPaciente(i, documento.nextLine());
                long finInserta = System.nanoTime();
                double tiempoInserta = (finInserta - inicioInserta) / 1_000_000_000.0;
                sumaTiempoI = sumaTiempoI + tiempoInserta;               
            }
            
            
            //Busca
            long inicioBusca = System.nanoTime();
            for (int i = 0; i < numeroDePacientes; i ++){
                String lab = generarNumerosAleatorios();
                arreglo.cuentaIndeticos(lab);
                long finBusca = System.nanoTime();
                double tiempoBusca = (finBusca - inicioBusca) / 1_000_000_000.0;
                sumaTiempoB = sumaTiempoB + tiempoBusca;
            }
            
            //Imrpimimos resultado
            System.out.printf("%-8d %-15.6f %-15.6f%n",numeroDePacientes, sumaTiempoI, sumaTiempoB);
            
            System.out.println(arreglo);

            
        }
            catch(FileNotFoundException e){
            System.out.println("No se encontro el archivo.");
            }

    }
}
