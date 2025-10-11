
package Hamburguesas;

/**
 *
 * @author ICA
 */
import java.io.*;
import java.util.*;

public class IterativoDP {
    public int m, n, t;

    public IterativoDP(int m, int n, int t) {
        this.m = m;
        this.n = n;
        this.t = t;
    }

    public void calcular() {
        long tiempoInicio = System.currentTimeMillis();

        try {
            int[] dp = new int[t + 1];
            Arrays.fill(dp, -1);
            dp[0] = 0;

            for (int i = 1; i <= t; i++) {
                if (i >= m && dp[i - m] != -1)
                    dp[i] = Math.max(dp[i], dp[i - m] + 1);
                if (i >= n && dp[i - n] != -1)
                    dp[i] = Math.max(dp[i], dp[i - n] + 1);

                if (System.currentTimeMillis() - tiempoInicio > 3000)
                    throw new RuntimeException("timeout");
            }

            if (dp[t] != -1) {
                int[] comb = obtenerCombinacion(t);
                System.out.printf("%d  %d  %d\n", comb[0]+comb[1], comb[0], comb[1]);
            } else {
                int i = t - 1;
                while (i >= 0 && dp[i] == -1) i--;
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
                IterativoDP dp = new IterativoDP(m, n, t);
                dp.calcular();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado.");
        }
    }
}
