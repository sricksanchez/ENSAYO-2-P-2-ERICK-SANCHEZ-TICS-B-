/**
 * @author Erick Ariel Sanchez Herrera
 */
import java.util.Scanner;
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int suma = 0;
        int numero;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            numero = entrada.nextInt();
            suma += numero;
        }
        double promedio = (double) suma / 10;
        System.out.println("• Suma total: " + suma);
        System.out.println("• Promedio:   " + promedio);

        entrada.close();
    }
}