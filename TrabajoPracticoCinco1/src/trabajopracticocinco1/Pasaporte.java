/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco1;

/**
 *
 * @author SFC
 */
public class Pasaporte {
    private String numero;
    private String fechaEmision;
    private Foto foto; // composicion
    private Titular titular; // asociacion bidireccional
    
    public Pasaporte(String numero, String fechaEmision, String imagen, String formato){
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Foto (imagen, formato); // composicion: se crea adentro
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
        titular.setPasaporte(this); // mantiene la bidireccion
    }

    public String getNumero() {
        return numero;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public Foto getFoto() {
        return foto;
    }

    

    
    
    
}
