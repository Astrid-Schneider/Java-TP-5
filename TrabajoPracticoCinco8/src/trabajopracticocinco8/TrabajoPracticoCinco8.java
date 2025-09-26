/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco8;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Usuario u = new Usuario("Ana Perez", "ana@mail.com");
        Documento d = new Documento("Contrato", "Contenido...", "ABC123HASH", "2025-10-01");

        // Agregación: la firma conoce al usuario
        d.getFirmaDigital().setUsuario(u);

        System.out.println("Doc: " + d.getTitulo());
        System.out.println("Firma: " + d.getFirmaDigital().getCodigoHash() + " | " + d.getFirmaDigital().getFecha());
        System.out.println("Usuario firmante: " + d.getFirmaDigital().getUsuario().getNombre());
    }
    
}
