/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco3;

/**
 *
 * @author SFC
 */
public class Libro {
    private String titulo;
    private String isbn;
    private Autor autor; // asociacion unidireccional
    private Editorial editorial; // agregacion 
    
    public Libro(String titulo, String isbn){
        this.titulo = titulo;
        this.isbn = isbn;
    }
    
    public void setAutor(Autor a){
        this.autor = a;
    }
    public void setEditorial(Editorial e){
        this.editorial = e;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public Autor getAutor() {
        return autor;
    }

    public Editorial getEditorial() {
        return editorial;
    }
    
    
}
