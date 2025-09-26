/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco6;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cliente cli = new Cliente("Ana Perez", "3499-123456");
        Mesa m = new Mesa("12", "4");
        Reserva r = new Reserva("2025-10-05", "21:30");

        r.setCliente(cli); // (unidireccional)
        r.setMesa(m);      // (agregación)

        System.out.println("Reserva: " + r.getFecha() + " " + r.getHora());
        System.out.println("Cliente: " + r.getCliente().getNombre() + " | Tel: " + r.getCliente().getTelefono());
        System.out.println("Mesa: " + r.getMesa().getNumero() + " | Capacidad: " + r.getMesa().getCapacidad());
    }
    
}
