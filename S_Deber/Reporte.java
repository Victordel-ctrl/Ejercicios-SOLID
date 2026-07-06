/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package S_Deber;

/**
 *
 * @author Admin
 */
public class Reporte {
    public void generarReporte(Libro libro) {
        System.out.println("Reporte del libro");
        System.out.println("Título: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor());
    }

}
