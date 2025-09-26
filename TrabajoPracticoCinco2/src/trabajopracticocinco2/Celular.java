/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco2;

/**
 *
 * @author SFC
 */
public class Celular {
   private String imei;
   private String marca;
   private String modelo;
   private Bateria bateria; //agregacion
   private Usuario usuario; // asociacion

public Celular (String imei, String marca, String modelo){
    this.imei = imei;
    this.marca = marca;
    this.modelo = modelo;
}
public void setBateria(Bateria b){
    this.bateria = b;
}
public void setUsuario(Usuario u){
    this.usuario = u;
    if (u != null){
        u.setCelular(this); // mantiene la bidireccion
    }
}

    public String getImei() {
        return imei;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public Bateria getBateria() {
        return bateria;
    }

    public Usuario getUsuario() {
        return usuario;
    }


}


