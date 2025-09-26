/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco9;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Paciente pac = new Paciente("Ana Perez", "Jerarquicos Salud");
        Profesional prof = new Profesional("Dr. Gomez", "Clinica Medica");
        CitaMedica cita = new CitaMedica("2025-11-02", "09:30");

        cita.setPaciente(pac);
        cita.setProfesional(prof);

        System.out.println("Cita: " + cita.getFecha() + " " + cita.getHora());
        System.out.println("Paciente: " + cita.getPaciente().getNombre() + " | Obra social: " + cita.getPaciente().getObraSocial());
        System.out.println("Profesional: " + cita.getProfesional().getNombre() + " | Especialidad: " + cita.getProfesional().getEspecialidad());
    }
    
}
