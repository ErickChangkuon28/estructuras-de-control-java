/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            entrada.useLocale(Locale.US);

            int cantidad = 0;
            double suma = 0;
            System.out.println("Ingrese un número positivo o uno negativo para terminar:");
            double numero = entrada.nextDouble();

            while (numero >= 0) {
                if (numero > 0) {
                    cantidad++;
                    suma += numero;
                }
                System.out.println("Ingrese un número positivo o uno negativo para terminar:");
                numero = entrada.nextDouble();
            }

            System.out.println("Cantidad de números ingresados: " + cantidad);
            System.out.println("Suma total: " + suma);
        }
    }
}
