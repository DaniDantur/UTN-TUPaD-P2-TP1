/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tupad.danieldantur;

import java.util.Scanner;

/**
 *
 * @author daniel
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2;
        
        System.out.print("Ingrese un número entero: ");
        num1 = input.nextInt();
        System.out.print("Ingrese otro número entero: ");
        num2 = input.nextInt();
        System.out.println("La división entera de " + num1 + " en " + num2 
                            + " es " + (num1 / num2));
        System.out.println("La división de " + num1 + " en " + num2 
                            + " es " + ((double)num1 / num2));
    }
}
