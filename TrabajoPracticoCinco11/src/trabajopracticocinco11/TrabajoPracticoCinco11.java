/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco11;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Artista a = new Artista("Soda Stereo", "Rock");
        Cancion c = new Cancion("De musica ligera");
        c.setArtista(a);

        Reproductor r = new Reproductor();
        r.reproducir(c); // dependencia de uso: pasa la Cancion por parámetro
    }
    
}
