/**
 * @author Erick Ariel Sanchez Herrera
 */
import java.util.Scanner;
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese la nota del estudiante: ");
        double nota = entrada.nextDouble();
        if (nota >= 7.0) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
        entrada.close();
    }
}