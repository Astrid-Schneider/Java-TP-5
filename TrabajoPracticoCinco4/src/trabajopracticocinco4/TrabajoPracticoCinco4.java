/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco4;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cliente cli = new Cliente("Maria Perez", "12345678");
        Banco bco = new Banco("Banco Nacion", "30-12345678-9");
        TarjetaDeCredito tc = new TarjetaDeCredito("4509 1234 5678 9010", "12/2027");

        tc.setBanco(bco);     // agregación
        tc.setCliente(cli);   // asociación bidireccional

        System.out.println("Cliente: " + cli.getNombre() + " | DNI: " + cli.getDni());
        System.out.println("Tarjeta: " + tc.getNumero() + " | Vence: " + tc.getFechaVencimiento());
        System.out.println("Banco: " + tc.getBanco().getNombre() + " | CUIT: " + tc.getBanco().getCuit());
        System.out.println("Cliente desde Tarjeta: " + tc.getCliente().getNombre());
        System.out.println("Tarjeta desde Cliente: " + cli.getTarjeta().getNumero());
    }
    
}
