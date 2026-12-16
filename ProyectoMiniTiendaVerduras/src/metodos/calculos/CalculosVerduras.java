package metodos.calculos;

public class CalculosVerduras {

    // Calcula el valor economico total del inventario (precio * stock)
    public static double calcularValorizacionTotal(double[] precios, int[] stock, int n) {
        double total = 0.0;
        for (int i = 0; i < n; i++) {
            total += precios[i] * stock[i];
        }
        return total;
    }

    // Suma recursivamente el total de unidades en stock
    public static int calcularStockTotalRecursivo(int[] stock, int indice, int n) {
        if (indice >= n) {
            return 0;
        }
        return stock[indice] + calcularStockTotalRecursivo(stock, indice + 1, n);
    }

    // Suma las unidades vendidas en la semana para una verdura (fila de la matriz)
    public static int calcularTotalVentasProducto(int[][] ventas, int fila, int diasSemana) {
        int suma = 0;
        for (int d = 0; d < diasSemana; d++) {
            suma += ventas[fila][d];
        }
        return suma;
    }

    // Calcula el ingreso en dolares de un dia especifico (columna de la matriz)
    public static double calcularIngresoDiario(double[] precios, int[][] ventas, int n, int dia) {
        double total = 0.0;
        for (int i = 0; i < n; i++) {
            total += precios[i] * ventas[i][dia];
        }
        return total;
    }
}
