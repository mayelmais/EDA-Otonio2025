
package Hamburguesas;

/**
 *
 * @author ICA
 */
import java.io.*;
import java.util.*;

public class RecursivoConMemo {
    public int m, n, t;
    private long tiempoInicio;
    private Map<Integer, Integer> memo = new HashMap<>();

    public RecursivoConMemo(int m, int n, int t) {
        this.m = m;
        this.n = n;
        this.t = t;
    }

    public int resolver(int tiempo) {
        if (System.currentTimeMillis() - tiempoInicio > 3000) throw new RuntimeException("timeout");
        if (tiempo == 0) return 0;
        if (tiempo < 0) return -1;
        if (memo.containsKey(tiempo)) return memo.get(tiempo);

        int usarM = resolver(tiempo - m);
        int usarN = resolver(tiempo - n);

        int resultado;
        if (usarM == -1 && usarN == -1) resultado = -1;
        else resultado = Math.max(usarM, usarN) + 1;

        memo.put(tiempo, resultado);
        return resultado;
    }

    public void calcular() {
        tiempoInicio = System.currentTimeMillis();
        try {
            int mejor = resolver(t);
            if (mejor != -1) {
                int[] comb = obtenerCombinacion(t);
                System.out.printf("%d  %d  %d\n", comb[0]+comb[1], comb[0], comb[1]);
            } else {
                int i = t - 1;
                while (i >= 0 && resolver(i) == -1) i--;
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
                RecursivoConMemo r = new RecursivoConMemo(m, n, t);
                r.calcular();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
        }
    }
}
