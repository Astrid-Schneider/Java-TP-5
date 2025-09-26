/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco1;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Titular t1 = new Titular ("Astrid Schneider", "30384637");
       
       Pasaporte p1 = new Pasaporte ("A12345", "01-01-2025", "fotoAstrid.png", "jpg");
       
       //asocio titular y pasaporte
       p1.setTitular(t1);
       
       
        System.out.println("Titular: " + t1.getNombre() + " DNI: " + t1.getDni());
        System.out.println("Pasaporte: " + p1.getNumero() + " Fecha: " + p1.getFechaEmision());
        System.out.println("Foto: " + p1.getFoto().getImagen() + " Formato: " + p1.getFoto().getFormato());

        
    }
    
}
