/*
 * Algoritmo21.java
 * Versión 1.0
 * Fecha: 21/11/2026
 * Copyright (c) 2026 Derick Santiago Santana Basilio.
 * Todos los derechos reservados. Uso académico.
 */
package proyectofinal.algoritmos;

import java.util.Scanner;


/**
 * Clase que registra calificaciones en una matriz y calcula el promedio
 * individual de cada estudiante, de cada clase y del grupo en general.
 *
 * @version 1.0, 21/11/2026
 * @author Derick Santiago Santana Basilio
 */
public class Algoritmo21 {

    /**
     * Solicita la cantidad de estudiantes, clases y sus calificaciones,
     * para posteriormente calcular e imprimir los promedios correspondientes.
     */
    public static void ejecutar() {
        Scanner lector = new Scanner(System.in);
        int estudiantes = 0;
        int clases = 0;
        double suma = 0;
        double promedio = 0;
        double sumaPromedios = 0;
        double promedioGeneral = 0;
        double[][] calificaciones;

        try {
            // Explicación de lo que hace el algoritmo (Requerimiento d)
            System.out.println("Este programa registra las calificaciones en "
                    + "una matriz y calcula el promedio de cada estudiante, "
                    + "de cada clase y de todo el grupo.");

            // Solicitar datos (Requerimientos)
            System.out.print("\nIngrese la cantidad de estudiantes "
                    + "(entero mayor a 0): ");
            estudiantes = lector.nextInt();
            System.out.print("\nIngrese la cantidad de clases "
                    + "(entero mayor a 0): ");
            clases = lector.nextInt();

            if ((estudiantes <= 0) || (clases <= 0)) {
                System.out.println("[Aviso]: Las cantidades de estudiantes y "
                        + "clases deben ser mayores a 0.");
            } else {
                calificaciones = new double[estudiantes][clases];

                // Las filas son estudiantes y las columnas son clases
                for (int i = 0; i < estudiantes; i++) {
                    for (int j = 0; j < clases; j++) {
                        System.out.print("\nIngrese la calificacion del "
                                + "estudiante " + (i + 1) + ", clase "
                                + (j + 1) + " (numero mayor o igual a 0): ");
                        calificaciones[i][j] = lector.nextDouble();

                        while (!((calificaciones[i][j] >= 0)
                                && (calificaciones[i][j] <= Double.MAX_VALUE))) {
                            System.out.print("[Aviso]: Ingrese una "
                                    + "calificacion valida mayor o igual a 0: ");
                            calificaciones[i][j] = lector.nextDouble();
                        }
                    }
                }

                // Promedio individual de cada estudiante
                System.out.println("\nPROMEDIOS POR ESTUDIANTE:");

                for (int i = 0; i < estudiantes; i++) {
                    suma = 0;

                    for (int j = 0; j < clases; j++) {
                        suma += calificaciones[i][j];
                    }

                    promedio = suma / clases;
                    sumaPromedios += promedio;
                    System.out.println("Estudiante " + (i + 1) + ": "
                            + promedio);
                }

                // Promedio de todos los estudiantes en cada clase
                System.out.println("\nPROMEDIOS POR CLASE:");

                for (int j = 0; j < clases; j++) {
                    suma = 0;

                    for (int i = 0; i < estudiantes; i++) {
                        suma += calificaciones[i][j];
                    }

                    promedio = suma / estudiantes;
                    System.out.println("Clase " + (j + 1) + ": " + promedio);
                }

                promedioGeneral = sumaPromedios / estudiantes;
                System.out.println("\nPROMEDIO GENERAL DEL GRUPO: "
                        + promedioGeneral);
            }
        } catch (Exception e) {
            System.out.println("[Error]: Debe ingresar cantidades enteras y "
                    + "calificaciones numericas validas.");
        }
    }
}