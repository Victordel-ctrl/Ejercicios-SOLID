/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package S_Deber;

/**
 *
 * @author Admin
 */
public class S_deber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Libro libro = new Libro("El Retrato de Dorian Gray", "Oscar Wilde");

        Prestamo prestamo = new Prestamo();
        prestamo.prestarLibro(libro);

        Reporte reporte = new Reporte();
        reporte.generarReporte(libro);
    }
    
}
