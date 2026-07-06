/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package I_Deber;

/**
 *
 * @author Admin
 */
public class I_deber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ImpresoraBasica basica = new ImpresoraBasica();
        basica.imprimir();

        ImpresoraMultifuncional multi = new ImpresoraMultifuncional();
        multi.imprimir();
        multi.escanear();
    }
    
}
