/**
 * @author Erick Ariel Sanchez Herrera
 */
import java.util.Scanner;
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantidad = 0;
        double sumaTotal = 0.0;
        double numero;
        System.out.println("Nota: Ingrese un número negativo para terminar.\n");
        System.out.print("Ingrese un número: ");
        numero = entrada.nextDouble();
        while (numero >= 0) {
            sumaTotal = sumaTotal + numero; 
            cantidad++;                     
            System.out.print("Ingrese otro número: ");
            numero = entrada.nextDouble();
        }
        System.out.println("• Cantidad de números válidos: " + cantidad);
        System.out.println("• Suma total de los números:   " + sumaTotal);
        entrada.close();
    }
}