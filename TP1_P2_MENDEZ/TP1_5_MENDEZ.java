/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp1_5_mendez;

/**
 *
 * @author Usuario
 */
import java.util.Scanner;

public class TP1_5_MENDEZ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Calculadora de Operaciones Básicas:");

        System.out.print("Por favor, ingresa el primer número entero: ");
        int numero1 = scanner.nextInt();

        System.out.print("Por favor, ingresa el segundo número entero: ");
        int numero2 = scanner.nextInt();

        scanner.close();

        int suma = numero1 + numero2;
        int resta = numero1 - numero2;
        int multiplicacion = numero1 * numero2;

        double division = 0;
        if (numero2 != 0) {
            division = (double) numero1 / numero2;
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        
        if (numero2 != 0) {
            System.out.println("División: " + division);
        } else {
            System.out.println("No se puede dividir por cero.");
        }
    }
}
