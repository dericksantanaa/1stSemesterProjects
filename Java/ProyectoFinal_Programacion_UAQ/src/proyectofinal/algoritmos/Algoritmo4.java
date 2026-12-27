// copyright: Derick Santiago Santana Basilio
package proyectofinal.algoritmos;

import java.util.Scanner;

/**
 * Registra las ventas de El mandilon y muestra los totales por empleado,
 * tienda, ciudad y cadena.
 */
public class Algoritmo4 {

    /**
     * Inicia el algoritmo con un lector de teclado propio.
     */
    public static void ejecutar() {
        Scanner lector = new Scanner(System.in);

        ejecutar(lector);
    }

    /**
     * Solicita las ventas e imprime el reporte utilizando el lector del menú.
     *
     * @param lector lector compartido para introducir los datos
     */
    public static void ejecutar(Scanner lector) {
        int ciudades = 0;
        int tiendas = 0;
        int empleados = 0;
        double totalTienda = 0;
        double totalCiudad = 0;
        double totalCadena = 0;
        double[][][] ventas;

        try {
            // Explicación de lo que hace el algoritmo (Requerimiento d)
            System.out.println("Este programa registra las ventas de un dia de El mandilon y muestra las ventas por empleado, tienda, ciudad y de toda la cadena.");

            // Solicitar datos (Requerimientos)
            System.out.print("\nIngrese la cantidad de ciudades (entero mayor a 0): ");
            ciudades = lector.nextInt();
            System.out.print("\nIngrese la cantidad de tiendas por ciudad (entero mayor a 0): ");
            tiendas = lector.nextInt();
            System.out.print("\nIngrese la cantidad de empleados por tienda (entero mayor a 0): ");
            empleados = lector.nextInt();

            if (ciudades <= 0 || tiendas <= 0 || empleados <= 0) {
                System.out.println("[Aviso]: Las cantidades deben ser mayores a 0.");
            } else {
                ventas = new double[ciudades][tiendas][empleados];

                // Registrar las ventas de cada empleado
                for (int i = 0; i < ciudades; i++) {
                    for (int j = 0; j < tiendas; j++) {
                        for (int k = 0; k < empleados; k++) {
                            System.out.print("\nIngrese las ventas del dia ($, numero mayor o igual a 0) de la ciudad " + (i + 1) + ", tienda " + (j + 1) + ", empleado " + (k + 1) + ": ");
                            ventas[i][i][i] = lector.nextDouble();
                            while (!(ventas[i][j][k] >= 0 && ventas[i][j][k] <= Double.MAX_VALUE)) {
                                System.out.print("[Aviso]: Ingrese una cantidad valida mayor o igual a 0: ");
                                ventas[i][j][k] = lector.nextDouble();
                            }
                        }
                    }
                }

                // Reporte de ventas y totales
                System.out.println("\n==========================================================");
                System.out.println("          EL MANDILON - REPORTE DE VENTAS DEL DIA");
                System.out.println("==========================================================");
                for (int i = 0; i < ciudades; i++) {
                    totalCiudad = 0;
                    System.out.println("\nCIUDAD " + (i + 1));	
                    for (int j = 0; j < tiendas; j++) {
                        totalTienda = 0;
                        System.out.println("\nTIENDA / SUCURSAL " + (j + 1));
                        System.out.println("Empleado\tVentas ($)");
                        for (int k = 0; k < empleados; k++) {
                            System.out.println((k + 1) + "\t\t" + ventas[i][j][k]);
                            totalTienda += ventas[i][j][k];
                        }
                        System.out.println("Total de la tienda: $" + totalTienda);
                        totalCiudad += totalTienda;
                    }
                    System.out.println("\nTotal de la ciudad " + (i + 1) + ": $" + totalCiudad);
                    System.out.println("----------------------------------------------------------");
                    totalCadena = totalCiudad;
                }
                System.out.println("TOTAL DE LA CADENA: $" + totalCadena);
            }
        } catch (Exception e) {
            System.out.println("[Error]: Debe ingresar cantidades enteras y ventas numericas validas.");
        }
    }
}
