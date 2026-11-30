/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.println("Ingrese un número entero:");
            int numero = entrada.nextInt();
            for (int factor = 1; factor <= 12; factor++) {
                long producto = (long) numero * factor;
                System.out.println(numero + " x " + factor + " = " + producto);
            }
        }
    }
}
