/*
 * Algoritmo13.java
 * Versión 1.0
 * Fecha: 21/11/2026
 * Copyright (c) 2026 Manuel Emilio Rodriguez Pelaez.
 * Todos los derechos reservados. Uso académico.
 */
package proyectofinal.algoritmos;

import java.util.Scanner;


/**
 * Clase que permite introducir una cantidad determinada de números enteros
 * en un arreglo y los muestra en pantalla en orden inverso.
 *
 * @version 1.0, 21/11/2026
 * @author Manuel Emilio Rodriguez Pelaez
 */
public class Algoritmo13 {

    /**
     * Solicita al usuario el tamaño y los elementos de un arreglo de enteros,
     * para posteriormente imprimirlos en orden inverso.
     */
    public static void ejecutar() {
        Scanner lector = new Scanner(System.in);
        int n = 0;
        int c = 0;
        int[] arreglo;

        try {
            // Explicación de lo que hace el algoritmo (Requerimiento d)
            System.out.println("Este programa determina un algoritmo que "
                    + "permite introducir n elementos de tipo entero en un "
                    + "arreglo, el programa mostrara impreso el arreglo en "
                    + "orden inverso a como fueron introducidos");

            // Solicitar datos (requerimientos)
            System.out.print("\nIngrese la cantidad de elementos que van a "
                    + "ir en el arreglo (entero): ");
            n = lector.nextInt();
            arreglo = new int[n];

            // Bucle para meter los elementos
            for (int i = 0; i < n; i++) {
                c = c + 1;
                System.out.print("\nIngrese el numero (entero) " + c + ": ");
                arreglo[i] = lector.nextInt();
            }

            // Bucle para imprimir los elementos en orden inverso
            for (int i = n - 1; i >= 0; i--) {
                c = i + 1;
                System.out.print("\nEl elemento " + c + " es: " + arreglo[i]);
            }
        } catch (Exception e) {
            System.out.println("[Error]: Debe ingresar un valor numérico "
                    + "válido entero.");
        }
    }
}