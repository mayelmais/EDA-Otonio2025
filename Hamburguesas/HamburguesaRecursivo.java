package Hamburguesas;

import java.io.*;
import java.util.*;

public class HamburguesaRecursivo {
    public int m;
    public int n;
    public int t;
    public int maxBurgers, bestM, bestN, bestTime;
    
    public HamburguesaRecursivo(int m, int n, int t) {
        this.m = m;
        this.n = n;
        this.t = t;
    }

    public HamburguesaRecursivo(int m, int n, int t, int i) {
        this.m = m;
        this.n = n;
        this.t = t;
        this.maxBurgers = 0;
        this.bestM = 0;
        this.bestN = 0;
        this.bestTime = t;
    }
    
    public void resuelve()

    public void resolver() {
        solve(0, 0, 0);
    }

    private void solve(int countM, int countN, int timeUsed) {
        if (timeUsed > t) return;

        int currentBurgers = countM + countN;
        int timeLeft = t - timeUsed;

        if (timeLeft < bestTime || (timeLeft == bestTime && currentBurgers > maxBurgers)) {
            maxBurgers = currentBurgers;
            bestM = countM;
            bestN = countN;
            bestTime = timeLeft;
        }

        solve(countM + 1, countN, timeUsed + m);
        solve(countM, countN + 1, timeUsed + n);
    }

    public void imprimirResultado() {
        if (bestTime == 0)
            System.out.printf("%d %d %d%n", maxBurgers, bestM, bestN);
        else
            System.out.printf("%d %d %d %d%n", maxBurgers, bestM, bestN, bestTime);
    }

    public static void main(String[] args) throws IOException {
        File file = new File("data/casos.txt");
        Scanner sc = new Scanner(file);

        while (sc.hasNextInt()) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int t = sc.nextInt();

            long start = System.currentTimeMillis();
            HamburguesaRecursivo homero = new HamburguesaRecursivo(m, n, t);
            homero.resolver();
            long end = System.currentTimeMillis();

            if (end - start > 3000)
                System.out.println("tiempo límite para resolver el problema excedido");
            else
                homero.imprimirResultado();
        }
        sc.close();
    }
}
