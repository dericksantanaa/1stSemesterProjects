/*
 * Algoritmo14.java
 * Versión 1.0
 * Fecha: 21/11/2026
 * Copyright (c) 2026 Derick Santiago Santana Basilio.
 * Todos los derechos reservados. Uso académico.
 */
package proyectofinal.algoritmos;

import java.util.Scanner;


/**
 * Clase que encuentra el número mayor y menor de un arreglo de enteros
 * y muestra sus posiciones originales contando desde 1.
 *
 * @version 1.0, 21/11/2026
 * @author Derick Santiago Santana Basilio
 */
public class Algoritmo14 {

    /**
     * Solicita los elementos de un arreglo de enteros, identifica los
     * valores mayor y menor, e imprime sus posiciones originales.
     */
    public static void ejecutar() {
        Scanner lector = new Scanner(System.in);
        int n = 0;
        int mayor = 0;
        int menor = 0;
        int[] arreglo;

        try {
            // Explicación de lo que hace el algoritmo (Requerimiento d)
            System.out.println("Este programa encuentra el numero mayor y "
                    + "menor de un arreglo y muestra sus posiciones "
                    + "originales, contando desde 1.");

            // Solicitar datos (Requerimientos)
            System.out.print("\nIngrese la cantidad de elementos del arreglo "
                    + "(entero mayor a 0): ");
            n = lector.nextInt();

            if (n <= 0) {
                System.out.println("[Aviso]: La cantidad de elementos debe "
                        + "ser mayor a 0.");
            } else {
                arreglo = new int[n];

                for (int i = 0; i < n; i++) {
                    System.out.print("\nIngrese el numero (entero) "
                            + (i + 1) + ": ");
                    arreglo[i] = lector.nextInt();
                }

                // Buscar el mayor y el menor sin cambiar el orden del arreglo
                mayor = arreglo[0];
                menor = arreglo[0];

                for (int i = 1; i < n; i++) {
                    if (arreglo[i] > mayor) {
                        mayor = arreglo[i];
                    }
                    if (arreglo[i] < menor) {
                        menor = arreglo[i];
                    }
                }

                // Mostrar todas las posiciones si un número se repite
                System.out.println("\nNumero mayor: " + mayor);
                System.out.print("Posiciones originales: ");

                for (int i = 0; i < n; i++) {
                    if (arreglo[i] == mayor) {
                        System.out.print((i + 1) + "\t");
                    }
                }

                System.out.println("\nNumero menor: " + menor);
                System.out.print("Posiciones originales: ");

                for (int i = 0; i < n; i++) {
                    if (arreglo[i] == menor) {
                        System.out.print((i + 1) + "\t");
                    }
                }

                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("[Error]: Debe ingresar un valor numerico "
                    + "valido entero.");
        }
    }
}