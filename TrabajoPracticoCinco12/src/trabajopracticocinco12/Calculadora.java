/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco12;

/**
 *
 * @author SFC
 */
public class Calculadora {
    
    public void calcular(Impuesto impuesto) {
        System.out.println("Calculo de impuesto de: " + impuesto.getContribuyente().getNombre());
        System.out.println("Importe: $" + impuesto.getMonto());
    }

    
}
