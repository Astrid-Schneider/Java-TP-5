/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco7;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Conductor cond = new Conductor("Ana Perez", "B123456");
        Motor m = new Motor("Nafta 1.6", "SN-001-A");
        Vehiculo v = new Vehiculo("AB123CD", "Fiesta");

        v.setMotor(m);         // agregación
        v.setConductor(cond);  // bidireccional

        System.out.println("Vehiculo: " + v.getPatente() + " | " + v.getModelo());
        System.out.println("Motor: " + v.getMotor().getTipo() + " | " + v.getMotor().getNumeroSerie());
        System.out.println("Conductor: " + v.getConductor().getNombre() + " | Licencia: " + v.getConductor().getLicencia());
        System.out.println("Vehiculo desde Conductor: " + cond.getVehiculo().getPatente());
    }
    
}
