/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco3;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Autor a = new Autor("Gabriel Rolon", "Argentina");
        Editorial e = new Editorial("Sudamericana", "Buenos Aires");
        Libro l = new Libro("La Felicidad", "9789870000000");

        l.setAutor(a);       // asociación 
        l.setEditorial(e);   // agregación

        System.out.println("Libro: " + l.getTitulo() + " (ISBN " + l.getIsbn() + ")");
        System.out.println("Autor: " + l.getAutor().getNombre() + " - " + l.getAutor().getNacionalidad());
        System.out.println("Editorial: " + l.getEditorial().getNombre() + " - " + l.getEditorial().getDireccion());
    }
    
}
