package DEdicion;

/**
 *
 * @author ICA
 */

public class DistanciaEdicionRecursiva {

    // Método público estático para que se pueda llamar desde Main
    public static int distancia(String a, String b) {
        return distancia(a, b, a.length(), b.length());
    }

    private static int distancia(String a, String b, int i, int j) {
        if (i == 0) return j;
        if (j == 0) return i;

        if (a.charAt(i - 1) == b.charAt(j - 1)) {
            return distancia(a, b, i - 1, j - 1);
        }

        int insertar = distancia(a, b, i, j - 1) + 1;
        int eliminar = distancia(a, b, i - 1, j) + 1;
        int reemplazar = distancia(a, b, i - 1, j - 1) + 2;

        return Math.min(insertar, Math.min(eliminar, reemplazar));
    }
}

