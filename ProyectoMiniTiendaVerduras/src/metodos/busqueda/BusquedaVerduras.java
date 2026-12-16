package metodos.busqueda;

import metodos.calculos.CalculosVerduras;

public class BusquedaVerduras {

    // Busqueda secuencial por nombre (ignora mayusculas/minusculas)
    public static int buscarPorNombre(String[] nombres, int n, String buscado) {
        for (int i = 0; i < n; i++) {
            if (nombres[i].equalsIgnoreCase(buscado)) {
                return i;
            }
        }
        return -1;
    }

    // Retorna el indice del dia (0..6) con mayor ingreso en dolares
    public static int obtenerDiaMayorIngreso(double[] precios, int[][] ventas, int n, int diasSemana) {
        int mejorDia = 0;
        double maxIngreso = CalculosVerduras.calcularIngresoDiario(precios, ventas, n, 0);

        for (int d = 1; d < diasSemana; d++) {
            double ingresoDia = CalculosVerduras.calcularIngresoDiario(precios, ventas, n, d);
            if (ingresoDia > maxIngreso) {
                maxIngreso = ingresoDia;
                mejorDia = d;
            }
        }
        return mejorDia;
    }
}
