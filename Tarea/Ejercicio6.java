/**
 * @author Erick Ariel Sanchez Herrera
 */
import java.util.Scanner;
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese un número (1 - 7): ");
        int dia = entrada.nextInt();
        switch (dia) {
            case 1:
                System.out.println("Día: Lunes");
                break;
            case 2:
                System.out.println("Día: Martes");
                break;
            case 3:
                System.out.println("Día: Miércoles");
                break;
            case 4:
                System.out.println("Día: Jueves");
                break;
            case 5:
                System.out.println("Día: Viernes");
                break;
            case 6:
                System.out.println("Día: Sábado");
                break;
            case 7:
                System.out.println("Día: Domingo");
                break;
            default:
                System.out.println("Error: Número fuera del rango permitido (1 - 7).");
                break;
        }
        entrada.close();
    }
}