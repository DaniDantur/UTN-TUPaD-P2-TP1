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
public class Ejercicio5 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int num1, num2;
        
        System.out.print("Ingrese unúmero entero: ");
        num1 = input.nextInt();
        System.out.print("Ingrese otro número entero: ");
        num2 = input.nextInt();
        
        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
        System.out.println(num1 + " / " + num2 + " = " + ((double)num1 / num2));
    }
}
