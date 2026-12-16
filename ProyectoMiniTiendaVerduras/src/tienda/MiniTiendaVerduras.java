package tienda;

import metodos.busqueda.BusquedaVerduras;
import metodos.calculos.CalculosVerduras;
import metodos.inventario.GestionInventarioVerduras;
import metodos.ordenamiento.OrdenamientoVerduras;
import metodos.utilidades.ValidacionUtil;

import java.util.Scanner;

public class MiniTiendaVerduras {

    static final int MAX_PRODUCTOS = 40;
    static final int DIAS_SEMANA = 7;
    static final String[] DIAS = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[MAX_PRODUCTOS];
        double[] precios = new double[MAX_PRODUCTOS];
        int[] stock = new int[MAX_PRODUCTOS];
        int[][] ventas = new int[MAX_PRODUCTOS][DIAS_SEMANA];

        int n = GestionInventarioVerduras.cargarDatosIniciales(nombres, precios, stock, ventas, DIAS_SEMANA);
        int opcion;

        do {
            opcion = mostrarMenu(sc);
            switch (opcion) {
                case 1 -> {
                    GestionInventarioVerduras.mostrarTablaInventario(nombres, precios, stock, n);
                    System.out.printf("Unidades totales: %d | Valorizacion total: $%.2f%n",
                            CalculosVerduras.calcularStockTotalRecursivo(stock, 0, n),
                            CalculosVerduras.calcularValorizacionTotal(precios, stock, n));
                }
                case 2 -> {
                    GestionInventarioVerduras.mostrarTablaInventario(nombres, precios, stock, n);
                    int idx = BusquedaVerduras.buscarPorNombre(
                            nombres, n, ValidacionUtil.leerTextoNoVacio(sc, "Verdura vendida: "));
                    if (idx == -1) {
                        System.out.println("Verdura no encontrada.");
                    } else {
                        int dia = ValidacionUtil.leerEnteroEnRango(sc, "Dia (1=Lun..7=Dom): ", 1, 7) - 1;
                        int cant = ValidacionUtil.leerEnteroEnRango(sc, "Cantidad: ", 1, 1000);
                        double total = GestionInventarioVerduras.registrarVenta(precios, stock, ventas, idx, dia, cant);
                        if (total == -1) {
                            System.out.println("Stock insuficiente.");
                        } else {
                            System.out.printf("Venta registrada. Total: $%.2f%n", total);
                        }
                    }
                }
                case 3 -> {
                    int pos = BusquedaVerduras.buscarPorNombre(
                            nombres, n, ValidacionUtil.leerTextoNoVacio(sc, "Nombre a buscar: "));
                    if (pos == -1) {
                        System.out.println("Verdura no encontrada.");
                    } else {
                        int vendidas = CalculosVerduras.calcularTotalVentasProducto(ventas, pos, DIAS_SEMANA);
                        System.out.printf("%s | Precio: $%.2f | Stock: %d | Ventas semana: %d%n",
                                nombres[pos], precios[pos], stock[pos], vendidas);
                    }
                }
                case 4 -> {
                    int tipo = ValidacionUtil.leerEnteroEnRango(
                            sc, "Ordenar por (1=Precio menor a mayor, 2=Alfabetico A-Z): ", 1, 2);
                    int cambios = (tipo == 1)
                            ? OrdenamientoVerduras.ordenarPorPrecioAsc(nombres, precios, stock, ventas, n, DIAS_SEMANA)
                            : OrdenamientoVerduras.ordenarPorNombreAZ(nombres, precios, stock, ventas, n, DIAS_SEMANA);
                    System.out.printf("Ordenado en %d intercambios.%n", cambios);
                    GestionInventarioVerduras.mostrarTablaInventario(nombres, precios, stock, n);
                }
                case 5 -> {
                    double totalSem = GestionInventarioVerduras.mostrarReporteSemanal(
                            nombres, precios, ventas, n, DIAS_SEMANA);
                    int mejorDia = BusquedaVerduras.obtenerDiaMayorIngreso(precios, ventas, n, DIAS_SEMANA);
                    System.out.printf("Ingreso semanal: $%.2f | Mejor dia: %s ($%.2f)%n",
                            totalSem, DIAS[mejorDia],
                            CalculosVerduras.calcularIngresoDiario(precios, ventas, n, mejorDia));
                }
                case 6 -> {
                    String nom = ValidacionUtil.leerTextoNoVacio(sc, "Nombre nueva verdura: ");
                    double pre = ValidacionUtil.leerDecimalPositivo(sc, "Precio ($): ");
                    int stk = ValidacionUtil.leerEnteroEnRango(sc, "Stock inicial: ", 0, 5000);
                    int nuevoN = GestionInventarioVerduras.agregarVerdura(
                            nombres, precios, stock, ventas, n, MAX_PRODUCTOS, DIAS_SEMANA, nom, pre, stk);
                    if (nuevoN > n) {
                        n = nuevoN;
                        System.out.println("Verdura agregada.");
                    }
                }
                case 7 -> {
                    int pos = BusquedaVerduras.buscarPorNombre(
                            nombres, n, ValidacionUtil.leerTextoNoVacio(sc, "Nombre a eliminar: "));
                    if (pos == -1) {
                        System.out.println("Verdura no encontrada.");
                    } else {
                        n = GestionInventarioVerduras.eliminarVerdura(nombres, precios, stock, ventas, n, pos, DIAS_SEMANA);
                        System.out.println("Verdura eliminada.");
                    }
                }
                case 8 -> {
                    int pos = BusquedaVerduras.buscarPorNombre(
                            nombres, n, ValidacionUtil.leerTextoNoVacio(sc, "Nombre a reabastecer: "));
                    if (pos == -1) {
                        System.out.println("Verdura no encontrada.");
                    } else {
                        int extra = ValidacionUtil.leerEnteroEnRango(sc, "Cantidad a sumar: ", 1, 5000);
                        int nuevoStk = GestionInventarioVerduras.reabastecerStock(stock, pos, extra);
                        System.out.printf("Nuevo stock de %s: %d%n", nombres[pos], nuevoStk);
                    }
                }
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static int mostrarMenu(Scanner sc) {
        System.out.println("\n=== MINITIENDA DE VERDURAS ===");
        System.out.println("1. Inventario y valorizacion");
        System.out.println("2. Registrar venta");
        System.out.println("3. Buscar verdura");
        System.out.println("4. Ordenar (precio o A-Z)");
        System.out.println("5. Reporte semanal de ventas");
        System.out.println("6. Agregar verdura");
        System.out.println("7. Eliminar verdura");
        System.out.println("8. Reabastecer stock");
        System.out.println("0. Salir");
        return ValidacionUtil.leerEnteroEnRango(sc, "Opcion: ", 0, 8);
    }
}
