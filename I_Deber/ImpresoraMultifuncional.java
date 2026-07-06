/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package I_Deber;

/**
 *
 * @author Admin
 */
public class ImpresoraMultifuncional implements IImprimible, IEscaneable{

    @Override
    public void imprimir() {
        System.out.println("La impresora multifuncional esta imprimiendo el documento...");
    }

    @Override
    public void escanear() {
        System.out.println("La impresora multifuncional esta escaneando el documento...");
    }
    
}
