/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco14;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Proyecto p = new Proyecto("Corto Institucional", 7);
        EditorVideo editor = new EditorVideo();
        editor.exportar("MP4", p); // dependencia de creación
    }
    
}
