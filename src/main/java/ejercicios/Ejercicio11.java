/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            entrada.useLocale(Locale.US);

            System.out.println("Para decimales, use punto.");

            System.out.println("Ingrese el número 1 de 10:");
            double mayor = entrada.nextDouble();
            double menor = mayor;
            for (int posicion = 2; posicion <= 10; posicion++) {
                System.out.println("Ingrese el número " + posicion + " de 10:");
                double numero = entrada.nextDouble();
                if (numero > mayor) {
                    mayor = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }
            System.out.println("Número mayor: " + mayor);
            System.out.println("Número menor: " + menor);
        }
    }
}
