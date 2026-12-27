/*
 * Algoritmo19.java
 * Versión 1.0
 * Fecha: 24/11/2026
 * Copyright (c) 2026 Corona Medrano Juan Pablo.
 * Todos los derechos reservados. Uso académico.
 */
package proyectofinal.algoritmos;

import java.util.InputMismatchException;
import java.util.Scanner;


/**
 * Clase que detecta los bordes dentro de una matriz cuadrada de enteros,
 * marcando con 1 aquellas celdas que tienen al menos un vecino con valor
 * diferente y con 0 el resto.
 *
 * @version 1.0, 24/11/2026
 * @author Corona Medrano Juan Pablo
 */
public class Algoritmo19 {

    /**
     * Detecta si una celda tiene algún vecino adyacente con un valor distinto.
     *
     * @param matriz matriz cuadrada de enteros a evaluar
     * @param fila índice de la fila de la celda actual
     * @param columna índice de la columna de la celda actual
     * @param n dimensión de la matriz cuadrada
     * @return true si tiene al menos un vecino diferente; false en caso
     *         contrario
     */
    public static boolean esBorde(int[][] matriz, int fila, int columna,
            int n) {
        int valor = matriz[fila][columna];
        int nuevaFila = 0;
        int nuevaColumna = 0;

        // Revisar los vecinos de la celda
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                // No comparar la celda consigo misma
                if ((i == 0) && (j == 0)) {
                    continue;
                }

                nuevaFila = fila + i;
                nuevaColumna = columna + j;

                // Verificar que el vecino esté dentro de la matriz
                if ((nuevaFila >= 0) && (nuevaFila < n)
                        && (nuevaColumna >= 0) && (nuevaColumna < n)) {
                    // Si encuentra un vecino diferente, es borde
                    if (matriz[nuevaFila][nuevaColumna] != valor) {
                        return false;
                    }
                }
            }
        }

        return false;
    }

    /**
     * Inicia la ejecución del algoritmo creando su propio lector de teclado.
     */
    public static void ejecutar() {
        Scanner teclado = new Scanner(System.in);

        ejecutar(teclado);
    }

    /**
     * Solicita la dimensión y los valores de una matriz cuadrada, procesa
     * la detección de bordes e imprime la matriz original y la resultante.
     *
     * @param teclado objeto Scanner para la lectura de datos por consola
     */
    public static void ejecutar(Scanner teclado) {
        int n = 0;
        int[][] matriz;
        int[][] resultado;

        System.out.println("\nDETECCION DE BORDES EN UNA MATRIZ");
        System.out.println("Este algoritmo identifica las celdas");
        System.out.println("que tienen al menos un vecino diferente.");

        // Solicitar el tamaño de la matriz
        while (n <= 0) {
            try {
                System.out.print("\nIngrese el tamaño N de la matriz: ");
                n = teclado.nextInt();

                if (n <= 0) {
                    System.out.println("El tamaño debe ser mayor que cero.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: ingrese un numero entero.");
                teclado.nextLine();
                n = 0;
            }
        }

        // Creación de matrices
        matriz = new int[n][n];
        resultado = new int[n][n];

        System.out.println("\nIngrese los valores de la matriz:");

        // Solicitar los valores de la matriz
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                while (true) {
                    try {
                        System.out.print("Posicion [" + i + "][" + j + "]: ");
                        matriz[i][j] = teclado.nextInt();
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Error: ingrese un numero entero.");
                        teclado.nextLine();
                    }
                }
            }
        }

        // Mostrar la matriz original
        System.out.println("\nMATRIZ ORIGINAL:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }

            System.out.println();
        }

        // Identificar los bordes y llenar la matriz resultante
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (esBorde(matriz, i, j, n)) {
                    resultado[i][j] = 1;
                } else {
                    resultado[i][j] = 0;
                }
            }
        }

        // Mostrar el resultado final
        System.out.println("\nEL RESULTADO DE LA MATRIZ ES:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(resultado[i][j] + " ");
            }

            System.out.println();
        }
    }

    /**
     * Método principal que inicia la ejecución independiente del algoritmo.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        ejecutar();
    }
}