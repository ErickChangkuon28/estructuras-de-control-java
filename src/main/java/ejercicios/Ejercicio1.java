/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            entrada.useLocale(Locale.US);

            System.out.println("Ingrese su nombre:");
            String nombre = entrada.nextLine();
            System.out.println("Ingrese su edad:");
            int edad = entrada.nextInt();
            entrada.nextLine();
            System.out.println("Ingrese su carrera:");
            String carrera = entrada.nextLine();
            System.out.println("Ingrese su estatura en metros (use punto decimal):");
            double estatura = entrada.nextDouble();

            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad + " años");
            System.out.println("Carrera: " + carrera);
            System.out.println("Estatura: " + estatura + " m");
        }
    }
}
