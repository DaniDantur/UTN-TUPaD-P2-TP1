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
public class Ejercicio4 {
    public static void main(String[] args) {
        String nombre;
        int edad;
        
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        nombre = input.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = input.nextInt();
        System.out.println("Nombre: " + nombre );
        System.out.println("Edad: " + edad);
    }
}
