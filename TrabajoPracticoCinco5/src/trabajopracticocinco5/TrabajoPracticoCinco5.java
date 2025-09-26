/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco5;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Propietario prop = new Propietario("Maria Hadad", "12345678");
        Computadora pc = new Computadora("Lenovo", "SN-001-ABC", "B550", "AMD");
        pc.setPropietario(prop);

        System.out.println("Propietario: " + prop.getNombre() + " | DNI: " + prop.getDni());
        System.out.println("PC: " + pc.getMarca() + " | Serie: " + pc.getNumeroSerie());
        System.out.println("Placa: " + pc.getPlacaMadre().getModelo() + " | Chipset: " + pc.getPlacaMadre().getChipset());
        System.out.println("Propietario desde PC: " + pc.getPropietario().getNombre());
        System.out.println("PC desde Propietario (serie): " + prop.getComputadora().getNumeroSerie());
    }
    
}
