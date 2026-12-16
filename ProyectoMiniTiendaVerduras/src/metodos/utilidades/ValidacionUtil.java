package metodos.utilidades;

import java.util.Scanner;

public class ValidacionUtil {

    // Lee un numero entero validando que sea numerico y este dentro de [min, max]
    public static int leerEnteroEnRango(Scanner sc, String mensaje, int min, int max) {
        int valor = 0;
        boolean valido = false;

        do {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                valor = sc.nextInt();
                sc.nextLine();
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.printf("Error: ingrese un numero entre %d y %d.%n", min, max);
                }
            } else {
                System.out.println("Error: debe ingresar un numero entero valido.");
                sc.nextLine();
            }
        } while (!valido);

        return valor;
    }

    // Lee un numero decimal validando que sea mayor a 0
    public static double leerDecimalPositivo(Scanner sc, String mensaje) {
        double valor = 0;
        boolean valido = false;

        do {
            System.out.print(mensaje);
            if (sc.hasNextDouble()) {
                valor = sc.nextDouble();
                sc.nextLine();
                if (valor > 0) {
                    valido = true;
                } else {
                    System.out.println("Error: el valor debe ser mayor que 0.");
                }
            } else {
                System.out.println("Error: debe ingresar un numero decimal valido.");
                sc.nextLine();
            }
        } while (!valido);

        return valor;
    }

    // Lee un texto validando que no este vacio
    public static String leerTextoNoVacio(Scanner sc, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.length() == 0) {
                System.out.println("Error: el texto no puede estar vacio.");
            }
        } while (texto.length() == 0);

        return texto;
    }
}
