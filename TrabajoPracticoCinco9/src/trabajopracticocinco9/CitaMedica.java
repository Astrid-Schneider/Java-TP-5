/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco9;

/**
 *
 * @author SFC
 */
public class CitaMedica {
    private String fecha;
    private String hora;
    private Paciente paciente;       // unidireccional
    private Profesional profesional; // unidireccional

    public CitaMedica(String fecha, String hora) {
        this.fecha = fecha;
        this.hora = hora;
    }

    public void setPaciente(Paciente p) { this.paciente = p; }
    public void setProfesional(Profesional prof) { this.profesional = prof; }

    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public Paciente getPaciente() { return paciente; }
    public Profesional getProfesional() { return profesional; }
    
}
