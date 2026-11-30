/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            entrada.useLocale(Locale.US);

            System.out.println("Ingrese una calificación entre 0 y 10 (use punto decimal):");
            double nota = entrada.nextDouble();

            if (!(nota >= 0 && nota <= 10)) {
                System.out.println("La calificación debe estar entre 0 y 10.");
            } else if (nota >= 9) {
                System.out.println("Excelente");
            } else if (nota >= 8) {
                System.out.println("Muy Bueno");
            } else if (nota >= 7) {
                System.out.println("Bueno");
            } else if (nota >= 5) {
                System.out.println("Regular");
            } else {
                System.out.println("Deficiente");
            }
        }
    }
}
