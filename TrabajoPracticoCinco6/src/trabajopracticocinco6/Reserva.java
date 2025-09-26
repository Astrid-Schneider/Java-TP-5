/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco6;

/**
 *
 * @author SFC
 */
public class Reserva {
    private String fecha;
    private String hora;
    private Cliente cliente; // asociación
    private Mesa mesa;       // agregación

    public Reserva(String fecha, String hora) {
        this.fecha = fecha;
        this.hora = hora;
    }

    public void setCliente(Cliente c) { this.cliente = c; }
    public void setMesa(Mesa m) { this.mesa = m; }

    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public Cliente getCliente() { return cliente; }
    public Mesa getMesa() { return mesa; }
    
}
