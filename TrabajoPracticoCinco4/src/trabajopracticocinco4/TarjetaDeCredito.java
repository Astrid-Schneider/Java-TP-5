/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco4;

/**
 *
 * @author SFC
 */
public class TarjetaDeCredito {
    private String numero;
    private String fechaVencimiento;
    private Banco banco; //Agregacion
    private Cliente cliente; // asociacion bidireccional
    
    public TarjetaDeCredito(String numero, String fechaVencimiento){
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setBanco(Banco b) {
        this.banco = b;
    }

    public void setCliente(Cliente c) {
        this.cliente = c;
        if (c != null){
            c.setTarjeta(this); // mantiene bidireccion
        }
    }

    public String getNumero() {
        return numero;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public Banco getBanco() {
        return banco;
    }

    public Cliente getCliente() {
        return cliente;
    }
            
            
    
}
