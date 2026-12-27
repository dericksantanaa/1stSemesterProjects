/*
 * Algoritmo8.java
 * Versión 1.0
 * Fecha: 24/11/2026
 * Copyright (c) 2026 Corona Medrano Juan Pablo.
 * Todos los derechos reservados. Uso académico.
 */
package proyectofinal.algoritmos;

import java.util.InputMismatchException;
import java.util.Scanner;


/**
 * Clase que calcula el seno de un ángulo en grados utilizando la serie
 * de Taylor.
 *
 * @version 1.0, 24/11/2026
 * @author Corona Medrano Juan Pablo
 */
public class Algoritmo8 {

    /**
     * Calcula el seno de un ángulo expresado en grados mediante una
     * aproximación con 10 términos de la serie de Taylor.
     *
     * @param anguloGrados ángulo en grados a evaluar
     * @return el valor aproximado del seno del ángulo
     */
    public static double calcularSeno(double anguloGrados) {
        double x = 0;
        double seno = 0;
        double termino = 0;
        int numeroTerminos = 10;
        double anguloReducido = 0;

        anguloReducido = (((anguloGrados % 360) + 540) % 360) - 180;
        x = Math.toRadians(anguloReducido);
        termino = x;

        // Suma y resta los términos de la serie
        for (int i = 0; i < numeroTerminos; i++) {
            seno = seno + termino;

            // Calcula el siguiente término de la serie
            termino = (termino * (-x * x))
                    / (((2 * i) + 2) * ((2 * i) + 3));
        }

        return seno;
    }

    /**
     * Solicita un ángulo al usuario, valida la entrada y muestra en pantalla
     * el resultado del seno calculado.
     */
    public static void ejecutar() {
        Scanner entrada = new Scanner(System.in);
        double anguloGrados = 0;

        try {
            System.out.println("================================");
            System.out.println("       CALCULAR EL SENO");
            System.out.println("================================");

            // Solicita el ángulo al usuario
            System.out.print("Ingresa el angulo en grados: ");
            anguloGrados = entrada.nextDouble();

            // Valida que el ángulo sea un número válido
            if (!Double.isFinite(anguloGrados)) {
                throw new IllegalArgumentException(
                        "El angulo debe ser un numero valido.");
            }

            // Llama al método para calcular el seno
            System.out.println("El seno del angulo es: "
                    + calcularSeno(anguloGrados));
        } catch (Exception e) {
            System.out.println("Error: Debes ingresar un numero.");
        }
    }
    
    
}