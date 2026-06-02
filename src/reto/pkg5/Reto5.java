/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reto.pkg5;

import java.util.Scanner;

/**
 *
 * @author Jose Antonio Espinosa Vieyra
 */
public class Reto5 {

    /**
     * @param args the command line arguments
     */
    
    //Este programa es para calcula el área de un triángulo
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("*** CALCULADORA DEL ÁREA DE UN TRIÁNGULO");
        
        System.out.println("Introduce la base del triángulo: ");
        double base = sc.nextDouble();
        
        System.out.println("Introduce la altura del triángulo: ");
        double altura = sc.nextDouble();
        
        double area = (base*altura)/2;
        
        System.out.println("El área del triangulo es: " + area);
        
        // Cambio rama pruebas
        
    }
    
}
