/**
 * @author Erick Ariel Sanchez Herrera
 */
import java.util.Scanner;
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        final String CLAVE_CORRECTA = "java2026";
        String intentoClave;
        do {
            System.out.print("Ingrese la contraseña: ");
            intentoClave = entrada.nextLine();
            if (!intentoClave.equals(CLAVE_CORRECTA)) {
                System.out.println("Contraseña incorrecta. Inténtelo de nuevo.\n");
            }
        } while (!intentoClave.equals(CLAVE_CORRECTA)); // Se repite mientras no coincida
        System.out.println("Acceso concedido.");
        entrada.close();
    }
}