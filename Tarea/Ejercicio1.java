/**
 * @author Erick Ariel Sanchez Herrera
 */
import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre;
        int edad;
        String carrera;
        double estatura;
        System.out.print("Ingrese su nombre completo: ");
        nombre = entrada.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = entrada.nextInt();
        System.out.print("Ingrese su carrera universitaria: ");
        carrera = entrada.nextLine();
        System.out.print("Ingrese su estatura (en metros, use coma o punto según su sistema): ");
        estatura = entrada.nextDouble();
        System.out.println("• Nombre:   " + nombre);
        System.out.println("• Edad:     " + edad + " años");
        System.out.println("• Carrera:  " + carrera);
        System.out.println("• Estatura: " + estatura + " m");
        entrada.close();
    }
}