/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco13;

/**
 *
 * @author SFC
 */
public class GeneradorQR {
        // Dependencia de creación: acá se instancia CodigoQR con 'new'
    public void generar(String valor, Usuario usuario) {
        CodigoQR qr = new CodigoQR(valor, usuario); 
        System.out.println("Generado QR para: " + usuario.getNombre() + " <" + usuario.getEmail() + ">");
        System.out.println("Valor del QR: " + qr.getValor());
    
}
}
