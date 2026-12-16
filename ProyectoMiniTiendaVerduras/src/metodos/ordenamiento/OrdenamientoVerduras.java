package metodos.ordenamiento;

public class OrdenamientoVerduras {

    // Ordena por precio de menor a mayor con burbuja y mueve vectores y matriz en paralelo
    public static int ordenarPorPrecioAsc(String[] nombres, double[] precios, int[] stock,
                                          int[][] ventas, int n, int diasSemana) {
        int intercambios = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (precios[j] > precios[j + 1]) {
                    intercambiarFilas(nombres, precios, stock, ventas, j, j + 1, diasSemana);
                    intercambios++;
                }
            }
        }
        return intercambios;
    }

    // Ordena alfabeticamente (A-Z) por nombre con burbuja y mueve vectores y matriz en paralelo
    public static int ordenarPorNombreAZ(String[] nombres, double[] precios, int[] stock,
                                         int[][] ventas, int n, int diasSemana) {
        int intercambios = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (nombres[j].compareToIgnoreCase(nombres[j + 1]) > 0) {
                    intercambiarFilas(nombres, precios, stock, ventas, j, j + 1, diasSemana);
                    intercambios++;
                }
            }
        }
        return intercambios;
    }

    // Intercambia dos posiciones sincronizadas en todos los arreglos
    private static void intercambiarFilas(String[] nombres, double[] precios, int[] stock,
                                         int[][] ventas, int a, int b, int diasSemana) {
        double auxPrecio = precios[a];
        precios[a] = precios[b];
        precios[b] = auxPrecio;

        String auxNombre = nombres[a];
        nombres[a] = nombres[b];
        nombres[b] = auxNombre;

        int auxStock = stock[a];
        stock[a] = stock[b];
        stock[b] = auxStock;

        for (int d = 0; d < diasSemana; d++) {
            int auxVenta = ventas[a][d];
            ventas[a][d] = ventas[b][d];
            ventas[b][d] = auxVenta;
        }
    }
}
