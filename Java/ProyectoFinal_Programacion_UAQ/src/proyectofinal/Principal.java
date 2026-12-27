// my teammates vibecoded the hell out of this LOL



/*
 * Principal.java
 * Versión 1.0
 * Fecha: 21/11/2026
 * Todos los derechos reservados. Uso académico.
 */
package proyectofinal;

import java.util.Scanner;
import proyectofinal.algoritmos.*;


/**
 * Clase Principal del Proyecto Final - Introducción a la Programación.
 * Universidad Autónoma de Querétaro (UAQ) - Facultad de Informática.
 *
 * @version 1.0, 21/11/2026
 * @author Grupo31
 */
public class Principal {

    /**
     * Método principal que despliega el menú de opciones y ejecuta el
     * algoritmo seleccionado por el usuario.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Scanner lectorTeclado = new Scanner(System.in);
        int opcionSeleccionada;
        boolean programaActivo = true;

        do {
            try {
                System.out.println("\n========================================"
                        + "==================");
                System.out.println("        UNIVERSIDAD AUTÓNOMA DE "
                        + "QUERÉTARO (UAQ)          ");
                System.out.println("                FACULTAD DE "
                        + "INFORMÁTICA                  ");
                System.out.println("             PROYECTO FINAL - MENÚ "
                        + "PRINCIPAL             ");
                System.out.println("=========================================="
                        + "================");
                System.out.println(" [4]  Reporte de ventas de El mandilon");
                System.out.println(" [8]  Calcular el seno de un ángulo");
                System.out.println(" [13] Arreglo en orden inverso");
                System.out.println(" [14] Valor mayor y menor en un arreglo");
                System.out.println(" [19] Bordes dentro de una matriz "
                        + "cuadrada");
                System.out.println(" [21] Promedios de estudiantes y clases");
                System.out.println(" [23] Suma acumulativa en diagonal "
                        + "principal de matriz");
                System.out.println(" [24] Salir del programa");
                System.out.print("\nPor favor, seleccione una de las opciones "
                        + "(valores enteros): ");

                opcionSeleccionada=lectorTeclado.nextInt();
                System.out.println();

                // Cada opción ejecuta directamente su respectiva clase
                switch (opcionSeleccionada) {
                    case 4:
                        System.out.println("--- Algoritmo 4: Reporte de ventas "
                                + "de El mandilon ---");
                        Algoritmo4.ejecutar(lectorTeclado);
                        // Consumir el salto de línea antes de la pausa del menú.
                        lectorTeclado.nextLine();
                        break;
                    case 8:
                        System.out.println("--- Algoritmo 8: Calcular el seno "
                                + "de un ángulo ---");
                        Algoritmo8.ejecutar();
                        break;
                    case 13:
                        System.out.println("--- Algoritmo 13: Arreglo en orden "
                                + "inverso ---");
                        Algoritmo13.ejecutar();
                        break;
                    case 14:
                        System.out.println("--- Algoritmo 14: Valor mayor y "
                                + "menor en el arreglo ---");
                        Algoritmo14.ejecutar();
                        break;
                    case 19:
                        System.out.println("--- Algoritmo 19: Bordes dentro de "
                                + "una matriz cuadrada ---");
                        Algoritmo19.ejecutar(lectorTeclado);
                        break;
                    case 21:
                        System.out.println("--- Algoritmo 21: Promedios de "
                                + "estudiantes y calificaciones ---");
                        Algoritmo21.ejecutar();
                        break;
                    case 23:
                        System.out.println("--- Algoritmo 23: Suma acumulativa "
                                + "en matriz ---");
                        Algoritmo23.ejecutar();
                        break;
                    case 24:
                        programaActivo = false;
                        System.out.println("Saliendo del programa. ");
                        break;
                    default:
                        System.out.println("[Aviso]: Opción no válida. "
                                + "Ingrese un número señalado.");
                        break;
                }

                // Espera antes de regresar al menú principal
                if ((opcionSeleccionada != 24) && programaActivo) {
                    System.out.println("\nPresione Enter para regresar al "
                            + "menú principal...");
                    lectorTeclado.nextLine();
                }
            } catch (Exception e) {
                System.out.println("\n[Error de Excepción]: Entrada inválida. "
                        + "Debe ingresar un número entero o señalado.");
                lectorTeclado.nextLine();
            }
        } while (programaActivo);
    }
}
