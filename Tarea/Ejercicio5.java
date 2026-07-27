/**
 * @author Erick Ariel Sanchez Herrera
 */
import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese una calificación (0 - 10): ");
        double nota = entrada.nextDouble();
        if (nota < 0 || nota > 10) {
            System.out.println("Error: Calificación fuera del rango permitido.");
        } else if (nota >= 9.0) {
            System.out.println("Rendimiento: Excelente");
        } else if (nota >= 8.0) {
            System.out.println("Rendimiento: Muy Bueno");
        } else if (nota >= 7.0) {
            System.out.println("Rendimiento: Bueno");
        } else if (nota >= 5.0) {
            System.out.println("Rendimiento: Regular");
        } else {
            System.out.println("Rendimiento: Deficiente");
        }
        entrada.close();
    }
}