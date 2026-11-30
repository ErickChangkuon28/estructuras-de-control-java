/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            long suma = 0;
            for (int posicion = 1; posicion <= 10; posicion++) {
                System.out.println("Ingrese el número entero " + posicion + " de 10:");
                int numero = entrada.nextInt();
                suma += numero;
            }
            double promedio = suma / 10.0;
            System.out.println("Suma: " + suma);
            System.out.println("Promedio: " + promedio);
        }
    }
}
