/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            System.out.println("Ingrese su edad:");
            int edad = entrada.nextInt();
            if (edad >= 18) {
                System.out.println("Es mayor de edad.");
            }
        }
    }
}
