/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco7;

/**
 *
 * @author SFC
 */
public class Vehiculo {
    private String patente;
    private String modelo;
    private Motor motor;        // agregación
    private Conductor conductor; // asociación bidireccional

    public Vehiculo(String patente, String modelo) {
        this.patente = patente;
        this.modelo = modelo;
    }

    public void setMotor(Motor m) { this.motor = m; }

    public void setConductor(Conductor c) {
        this.conductor = c;
        if (c != null) { c.setVehiculo(this); } // sincroniza el otro lado
    }

    public String getPatente() { return patente; }
    public String getModelo() { return modelo; }
    public Motor getMotor() { return motor; }
    public Conductor getConductor() { return conductor; }
    
}
