/**
 * @author Sizalima Sanmartin Ricardo Esteban
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            final String claveCorrecta = "java2026";
            String clave;
            do {
                System.out.println("Ingrese la contraseña:");
                clave = entrada.nextLine();
            } while (!claveCorrecta.equals(clave));
            System.out.println("Acceso concedido.");
        }
    }
}
