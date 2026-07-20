/**
 * @author Erick Ariel Sanchez Herrera
 */

import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num1, num2;
        System.out.print("Ingrese el primer número entero: ");
        num1 = entrada.nextInt();
        System.out.print("Ingrese el segundo número entero: ");
        num2 = entrada.nextInt();
        System.out.println("• Suma:           " + (num1 + num2));
        System.out.println("• Resta:          " + (num1 - num2));
        System.out.println("• Multiplicación: " + (num1 * num2));
        if (num2 != 0) {
            double division = (double) num1 / num2;
            int residuo = num1 % num2;
            System.out.println("• División:       " + division);
            System.out.println("• Residuo (Mod):  " + residuo);
        } else {
            System.out.println("• División:       Error (No se puede dividir entre cero)");
            System.out.println("• Residuo (Mod):  Error (No existe residuo con divisor cero)");
        }
        entrada.close();
    }
}