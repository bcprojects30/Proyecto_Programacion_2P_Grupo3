package metodos.inventario;

import metodos.busqueda.BusquedaVerduras;
import metodos.calculos.CalculosVerduras;

public class GestionInventarioVerduras {

    // Precarga 25 verduras (10 base + 15 adicionales dentro de los 20+ pedidos)
    public static int cargarDatosIniciales(String[] nombres, double[] precios, int[] stock,
                                           int[][] ventas, int diasSemana) {
        String[] nomInit = {
            "Tomate", "Cebolla", "Papa", "Zanahoria", "Lechuga",
            "Brocoli", "Pimiento", "Pepino", "Espinaca", "Ajo",
            "Cilantro", "Perejil", "Apio", "Rabanos", "Remolacha",
            "Coliflor", "Calabacin", "Choclo", "Arveja", "Vainita",
            "Cebolla Blanca", "Tomate Rinon", "Papa Chola", "Yuca", "Camote"
        };
        double[] preInit = {
            1.20, 0.90, 0.75, 0.85, 0.60,
            1.50, 1.10, 0.70, 1.00, 2.50,
            0.50, 0.50, 0.80, 0.65, 0.95,
            1.35, 0.85, 0.55, 1.40, 1.25,
            1.00, 1.30, 0.85, 0.70, 0.80
        };
        int[] stkInit = {
            40, 50, 80, 45, 30,
            25, 35, 28, 22, 18,
            30, 25, 24, 26, 28,
            20, 32, 45, 27, 29,
            35, 38, 60, 50, 42
        };
        int[][] venInit = {
            {5, 6, 4, 7, 8, 10, 9},
            {4, 5, 6, 5, 7, 9, 8},
            {10, 12, 9, 11, 14, 18, 15},
            {6, 5, 7, 6, 8, 9, 7},
            {3, 4, 3, 5, 6, 7, 5},
            {2, 3, 2, 4, 5, 6, 4},
            {4, 3, 5, 4, 6, 8, 6},
            {3, 2, 4, 3, 5, 6, 5},
            {2, 3, 2, 3, 4, 5, 4},
            {1, 2, 1, 2, 3, 4, 2},
            {4, 4, 3, 5, 6, 7, 6},
            {3, 3, 2, 4, 5, 6, 5},
            {2, 2, 3, 3, 4, 5, 4},
            {2, 3, 2, 3, 4, 5, 3},
            {3, 2, 3, 4, 4, 6, 5},
            {2, 2, 2, 3, 4, 5, 3},
            {3, 4, 3, 4, 5, 6, 5},
            {5, 4, 5, 6, 7, 9, 8},
            {2, 3, 2, 3, 4, 5, 4},
            {3, 2, 3, 4, 4, 6, 4},
            {4, 4, 5, 4, 6, 7, 6},
            {5, 5, 4, 6, 7, 9, 8},
            {7, 8, 6, 8, 10, 12, 10},
            {5, 6, 5, 6, 8, 9, 7},
            {4, 5, 4, 5, 6, 8, 6}
        };

        int cantidad = nomInit.length;
        for (int i = 0; i < cantidad; i++) {
            nombres[i] = nomInit[i];
            precios[i] = preInit[i];
            stock[i] = stkInit[i];
            for (int d = 0; d < diasSemana; d++) {
                ventas[i][d] = venInit[i][d];
            }
        }
        return cantidad;
    }

    // Imprime el inventario en formato tabular con printf
    public static void mostrarTablaInventario(String[] nombres, double[] precios, int[] stock, int n) {
        System.out.println("\n+------+----------------------+------------+------------+--------------+");
        System.out.printf("| %-4s | %-20s | %10s | %10s | %12s |%n",
                "No.", "Verdura", "Precio($)", "Stock", "Subtotal($)");
        System.out.println("+------+----------------------+------------+------------+--------------+");
        for (int i = 0; i < n; i++) {
            double subtotal = precios[i] * stock[i];
            System.out.printf("| %-4d | %-20s | %10.2f | %10d | %12.2f |%n",
                    (i + 1), nombres[i], precios[i], stock[i], subtotal);
        }
        System.out.println("+------+----------------------+------------+------------+--------------+");
    }

    // Registra una venta descontando stock y acumulando en la matriz
    public static double registrarVenta(double[] precios, int[] stock, int[][] ventas,
                                        int idx, int dia, int cantidad) {
        if (cantidad > stock[idx]) {
            return -1;
        }
        stock[idx] -= cantidad;
        ventas[idx][dia] += cantidad;
        return Math.round((precios[idx] * cantidad) * 100.0) / 100.0;
    }

    // Agrega una nueva verdura validando capacidad maxima y duplicados
    public static int agregarVerdura(String[] nombres, double[] precios, int[] stock, int[][] ventas,
                                     int n, int maxProductos, int diasSemana,
                                     String nombre, double precio, int cantInicial) {
        if (n >= maxProductos) {
            System.out.println("Error: capacidad maxima alcanzada (" + maxProductos + ").");
            return n;
        }
        if (BusquedaVerduras.buscarPorNombre(nombres, n, nombre) != -1) {
            System.out.println("Error: esa verdura ya existe en el inventario.");
            return n;
        }
        nombres[n] = nombre;
        precios[n] = precio;
        stock[n] = cantInicial;
        for (int d = 0; d < diasSemana; d++) {
            ventas[n][d] = 0;
        }
        return n + 1;
    }

    // Elimina una verdura desplazando los elementos siguientes hacia la izquierda
    public static int eliminarVerdura(String[] nombres, double[] precios, int[] stock,
                                      int[][] ventas, int n, int idx, int diasSemana) {
        for (int i = idx; i < n - 1; i++) {
            nombres[i] = nombres[i + 1];
            precios[i] = precios[i + 1];
            stock[i] = stock[i + 1];
            for (int d = 0; d < diasSemana; d++) {
                ventas[i][d] = ventas[i + 1][d];
            }
        }
        return n - 1;
    }

    // Reabastece el stock de un producto existente
    public static int reabastecerStock(int[] stock, int idx, int cantidadExtra) {
        stock[idx] += cantidadExtra;
        return stock[idx];
    }

    // Muestra la tabla semanal de ventas y retorna el ingreso total de la semana
    public static double mostrarReporteSemanal(String[] nombres, double[] precios,
                                               int[][] ventas, int n, int diasSemana) {
        double totalSemanal = 0.0;
        System.out.println("\n+--------------------+-----+-----+-----+-----+-----+-----+-----+-------+------------+");
        System.out.printf("| %-18s | %3s | %3s | %3s | %3s | %3s | %3s | %3s | %5s | %10s |%n",
                "Verdura", "Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom", "Total", "Ingreso($)");
        System.out.println("+--------------------+-----+-----+-----+-----+-----+-----+-----+-------+------------+");

        for (int i = 0; i < n; i++) {
            int totalProd = CalculosVerduras.calcularTotalVentasProducto(ventas, i, diasSemana);
            double ingresoProd = totalProd * precios[i];
            totalSemanal += ingresoProd;

            System.out.printf("| %-18s | %3d | %3d | %3d | %3d | %3d | %3d | %3d | %5d | %10.2f |%n",
                    nombres[i],
                    ventas[i][0], ventas[i][1], ventas[i][2], ventas[i][3],
                    ventas[i][4], ventas[i][5], ventas[i][6],
                    totalProd, ingresoProd);
        }
        System.out.println("+--------------------+-----+-----+-----+-----+-----+-----+-----+-------+------------+");
        return totalSemanal;
    }
}
