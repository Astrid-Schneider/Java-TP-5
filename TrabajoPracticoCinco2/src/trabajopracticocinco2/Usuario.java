/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco2;

/**
 *
 * @author SFC
 */
public class Usuario {
    private String nombre;
    private String dni;
    private Celular celular; //asociacion 
    
    public Usuario(String nombre, String dni){
        this.nombre = nombre;
        this.dni = dni;
    }
    
    public void setCelular (Celular celular){
        this.celular = celular;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public Celular getCelular() {
        return celular;
    }
    
    
    
}
