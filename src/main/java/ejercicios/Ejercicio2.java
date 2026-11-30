/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.println("Ingrese el primer número entero:");
            int primero = entrada.nextInt();
            System.out.println("Ingrese el segundo número entero:");
            int segundo = entrada.nextInt();

            System.out.println("Suma: " + ((long) primero + segundo));
            System.out.println("Resta: " + ((long) primero - segundo));
            System.out.println("Multiplicación: " + ((long) primero * segundo));
            if (segundo != 0) {
                System.out.println("División: " + ((double) primero / segundo));
                System.out.println("Residuo: " + (primero % segundo));
            } else {
                System.out.println("La división y el residuo "
                        + "no se pueden calcular con divisor cero.");
            }
        }
    }
}
