
package Hamburguesas;

/**
 *
 * @author ICA
 */
import java.io.*;
import java.util.*;

public class RecursivoSinMemo {
    public int m, n, t;
    private long tiempoInicio;

    public RecursivoSinMemo(int m, int n, int t) {
        this.m = m;
        this.n = n;
        this.t = t;
    }

    public int resolver(int tiempo) {
        if(System.currentTimeMillis() - tiempoInicio > 3000)
            throw new RuntimeException("timeout");
        if(tiempo == 0) 
            return 0;
        if(tiempo < 0) 
            return -1;

        int usarM = resolver(tiempo - m);
        int usarN = resolver(tiempo - n);

        if (usarM == -1 && usarN == -1) 
            return -1;
        return Math.max(usarM, usarN) + 1;
    }

    public void calcular() {
        tiempoInicio = System.currentTimeMillis();
        try {
            int mejor = resolver(t);
            if (mejor != -1) {
                int[] comb = obtenerCombinacion(t);
                System.out.printf("%d  %d  %d\n", comb[0]+comb[1], comb[0], comb[1]);
            } 
            else {
                int i = t - 1;
                while (i >= 0 && resolver(i) == -1) 
                    i--;
                int mejor2 = resolver(i);
                int[] comb = obtenerCombinacion(i);
                System.out.printf("%d  %d  %d  %d\n", comb[0]+comb[1], comb[0], comb[1], t - i);
            }
        } catch (RuntimeException e) {
            System.out.println("tiempo limite para resolver el problema excedido");
        }
    }

    private int[] obtenerCombinacion(int tiempo) {
        for (int i = 0; i <= tiempo / m; i++) {
            int resto = tiempo - i * m;
            if (resto % n == 0) {
                int j = resto / n;
                return new int[]{i, j};
            }
        }
        return new int[]{0, 0};
    }

    public static void main(String[] args) {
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
    }
}
