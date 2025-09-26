/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco10;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Titular t = new Titular("Ana Perez", "12345678");
        CuentaBancaria c = new CuentaBancaria("0000000000000000000000", 15000.0, "ABCD1234", "2025-10-10");
        c.setTitular(t);

        System.out.println("Titular: " + t.getNombre() + " | DNI: " + t.getDni());
        System.out.println("Cuenta: " + c.getCbu() + " | Saldo: " + c.getSaldo());
        System.out.println("Clave: " + c.getClaveSeguridad().getCodigo()
                + " | Ultima mod.: " + c.getClaveSeguridad().getUltimaModificacion());
        System.out.println("Cuenta desde Titular: " + t.getCuenta().getCbu());
    }
    
}
