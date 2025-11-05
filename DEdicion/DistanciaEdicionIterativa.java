
package DEdicion;

/**
 *
 * @author ICA
 */

public class DistanciaEdicionIterativa {

    public static int distancia(String a, String b) {
        int m = a.length();
        int n = b.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int insertar = dp[i][j - 1] + 1;
                    int eliminar = dp[i - 1][j] + 1;
                    int reemplazar = dp[i - 1][j - 1] + 2;
                    dp[i][j] = Math.min(insertar, Math.min(eliminar, reemplazar));
                }
            }
        }

        return dp[m][n];
    }
}

