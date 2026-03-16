/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package totalcompra;

import java.util.Scanner;

public class TotalCompra {

     static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
     }
        
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();

        System.out.print("Ingrese la cantidad: ");
        int cantidad = sc.nextInt();

        double resultado = calcularTotal(precio, cantidad);

        System.out.println("Total a pagar: $" + resultado);

        sc.close();
    }
}
 