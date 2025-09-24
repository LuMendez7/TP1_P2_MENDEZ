/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp1_8_mendez;

/**
 *
 * @author Usuario
 */
import java.util.Scanner;

public class TP1_8_MENDEZ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("División de Números Decimales");
        System.out.print("Ingresa el dividendo (número 1): ");
        double dividendo = scanner.nextDouble();

        System.out.print("Ingresa el divisor (número 2): ");
        double divisor = scanner.nextDouble();

        // Realizamos la división de punto flotante
        double resultado = dividendo / divisor;

        System.out.println("\nResultado de la división decimal: " + resultado);

        scanner.close();
    }
}
