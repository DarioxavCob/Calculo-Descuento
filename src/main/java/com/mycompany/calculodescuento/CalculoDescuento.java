/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento;
import java.util.Scanner;

/**
 *
 * @author dcobo
 */
public class CalculoDescuento {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Primer descuento: monto ingresado por consola, descuento 10% por defecto
        System.out.print("Ingrese el monto total para descuento por defecto (10%): ");
        double monto1 = scanner.nextDouble();
        double descuento1 = calcularDescuento(monto1);
        double total1 = monto1 - descuento1;
        System.out.println("Descuento aplicado (10% por defecto): $" + descuento1);
        System.out.println("Monto final a pagar: $" + total1);
        
        // Segundo descuento: monto y porcentaje definidos en el código
        double monto2 = total1;
        double porcentajeDescuento2 = 15.0;
        double descuento2 = calcularDescuento(total1, porcentajeDescuento2);
        double total2 = monto2 - descuento2;
        System.out.println("Descuento aplicado (" + porcentajeDescuento2 + "%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + total2);
        scanner.close();
    }
    // Método que recibe montoTotal y porcentajeDescuento
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }
    // Método que recibe solo montoTotal y aplica 10% por defecto
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10);
    }
}
