/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco11;

/**
 *
 * @author SFC
 */
public class Cancion {
    private String titulo;
    private Artista artista; // Asociación

    public Cancion(String titulo) {
        this.titulo = titulo;
    }

    public void setArtista(Artista a) {
        this.artista = a;
    }

    public String getTitulo() {
        return titulo;
    }

    public Artista getArtista() {
        return artista;
    }
    
    
    
}
