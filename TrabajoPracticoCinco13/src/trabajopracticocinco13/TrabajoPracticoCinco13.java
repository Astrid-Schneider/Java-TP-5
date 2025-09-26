/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco13;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Usuario u = new Usuario("Ana Gomez", "ana@gomez.com");
        GeneradorQR g = new GeneradorQR();
        g.generar("ABC-123-XYZ", u); // dependencia de creación: GeneradorQR crea CodigoQR
    }
    
}
