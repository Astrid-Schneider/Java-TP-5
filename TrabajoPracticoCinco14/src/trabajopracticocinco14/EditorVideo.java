/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopracticocinco14;

/**
 *
 * @author SFC
 */
public class EditorVideo {
        // Dependencia de creación: acá se instancia Render con 'new'
    public void exportar(String formato, Proyecto proyecto) {
        Render r = new Render(formato, proyecto); 
        System.out.println("Exportando proyecto: " + proyecto.getNombre()
                + " (" + proyecto.getDuracionMin() + " min) "
                + "a formato: " + r.getFormato());
    
}
}
