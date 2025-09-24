/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp1_4_mendez;

/**
 *
 * @author Usuario
 */
import java.util.Scanner;

public class TP1_4_MENDEZ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Por favor, ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Por favor, ingresa tu edad: ");
        int edad = scanner.nextInt();

        scanner.close();

        System.out.println("\nDatos del usuario");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
    }
}