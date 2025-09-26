/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticocinco2;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoCinco2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Usuario u = new Usuario ("Astrid", "30384637");
       Celular c = new Celular ("356789012345678", "Samsung", "A54");
       Bateria b = new Bateria ("EB-BA546ABY", "5000mAh");
    
        c.setBateria (b); //agregacion
        c.setUsuario (u); // asociacion
    
        System.out.println("");
        
        System.out.println("Usuario: " + u.getNombre() + " DNI: " + u.getDni()+ "\n");
        System.out.println("Celular: " + c.getMarca()+ " " + c.getModelo() +  " (IMEI " + c.getImei() + ")\n" );
        System.out.println("Bateria: " + c.getBateria().getModelo() + " - " + c.getBateria().getCapacidad() + "\n" );
        System.out.println("Usuario desde Celular: " + c.getUsuario().getNombre() + "\n");
        System.out.println("Celular desde Usuario (IMEI): " + u.getCelular().getImei());


    }
    
    
}
