/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package D_Deber;

/**
 *
 * @author Admin
 */
public class Notificacion {
    
    private IServicioNotificacion servicio;

    public Notificacion() {
    }

    public Notificacion(IServicioNotificacion servicio) {
        this.servicio = servicio;
    }


    public void notificar(String mensaje) {
        servicio.enviarMensaje(mensaje);
    }
}
