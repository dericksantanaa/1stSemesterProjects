/*
 * Algoritmo23.java
 * Versión 1.0
 * Fecha: 21/11/2026
 * Copyright (c) 2026 Diego Alessandro Luna Rico.
 * Todos los derechos reservados. Uso académico.
 */
package proyectofinal.algoritmos;

import java.util.Scanner;


/**
 * Clase que solicita una matriz cuadrada de NxN e imprime una nueva matriz
 * donde los elementos hasta la diagonal principal representan la suma
 * acumulativa de la fila y el resto se rellena con ceros.
 *
 * @version 1.0, 21/11/2026
 * @author Diego Alessandro Luna Rico
 */
public class Algoritmo23 {

    /**
     * Solicita la dimensión y los valores de una matriz de enteros, muestra
     * la matriz original y genera la matriz con sumas acumulativas.
     */
    public static void ejecutar() {
        Scanner lector = new Scanner(System.in);
        int n = 0;
        int c = 0;
        int cc = 0;
        int resultado = 0;
        int[][] arreglo;

        try {
            // Explicación de lo que hace el algoritmo (Requerimiento d)
            System.out.println("Este programa determina un programa que "
                    + "acepte una matriz de NxN e imprime una nueva matriz "
                    + "donde los elementos en la diagonal principal son la "
                    + "suma acumulativa de los elementos en la fila hasta "
                    + "ese punto. Los elementos fuera de la diagonal deben "
                    + "mantenerse como 0.");

            // Solicitar datos (Requerimientos)
            System.out.print("\nIngrese el tamano de la matriz "
                    + "(tipo de dato entero): ");
            n = lector.nextInt();
            arreglo = new int[n][n];

            // Lógica de bucles para pedir valores del arreglo
            for (int ii = 0; ii < n; ii++) {
                for (int i = 0; i < n; i++) {
                    // Contadores
                    cc = ii + 1;
                    c = i + 1;

                    // Pedir valor del arreglo
                    System.out.print("\nIngrese el numero (entero) "
                            + cc + ", " + c + ": ");
                    arreglo[ii][i] = lector.nextInt();
                }
            }

            // Matriz original
            System.out.println("MATRIZ ORIGINAL:");

            for (int ii = 0; ii < n; ii++) {
                resultado = 0;

                for (int i = 0; i < n; i++) {
                    System.out.print(arreglo[ii][i] + "\t");
                }

                System.out.println();
            }

            // Matriz pedida
            System.out.println("MATRIZ PEDIDA:");

            for (int ii = 0; ii < n; ii++) {
                resultado = 0;

                for (int i = 0; i < n; i++) {
                    if (i <= ii) {
                        resultado += arreglo[ii][i];
                        System.out.print(resultado + "\t");
                    } else {
                        System.out.print(0 + "\t");
                    }
                }

                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("[Error]: Debe ingresar un valor numérico "
                    + "válido entero.");
        }
    }
}