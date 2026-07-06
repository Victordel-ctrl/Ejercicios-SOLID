/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package D_Deber;

/**
 *
 * @author Admin
 */
public class D_deber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        IServicioNotificacion correo = new CorreoElectronico();

        Notificacion notificacion = new Notificacion(correo);

        notificacion.notificar("Su pedido ha sido enviado.");

    }

    
}
