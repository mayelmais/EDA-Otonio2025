
package DEdicion;

import java.util.HashMap;

/**
 *
 * @author ICA
 */

public class DistanciaEdicionMemoizada {

    public static int distancia(String a, String b) {
        HashMap<String, Integer> memo = new HashMap<>();
        return distancia(a, b, a.length(), b.length(), memo);
    }

    private static int distancia(String a, String b, int i, int j, HashMap<String, Integer> memo) {
        String clave = i + "," + j;
        if (memo.containsKey(clave)) return memo.get(clave);

        if (i == 0) return j;
        if (j == 0) return i;

        int resultado;
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
            resultado = distancia(a, b, i - 1, j - 1, memo);
        } else {
            int insertar = distancia(a, b, i, j - 1, memo) + 1;
            int eliminar = distancia(a, b, i - 1, j, memo) + 1;
            int reemplazar = distancia(a, b, i - 1, j - 1, memo) + 2;
            resultado = Math.min(insertar, Math.min(eliminar, reemplazar));
        }

        memo.put(clave, resultado);
        return resultado;
    }
}

