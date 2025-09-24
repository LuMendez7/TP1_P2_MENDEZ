/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp1_8_mendez;

import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class TP1_9_MENDEZ {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine(); // Solución: se cambió nextInt() por nextLine()

        System.out.println("Hola, " + nombre);

        scanner.close(); // Buena práctica: cerrar el objeto Scanner
    }
}
