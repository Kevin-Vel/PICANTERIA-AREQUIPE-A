package controlador;

import notificaciones.SujetoNotificacionPedido;

// GRASP – Controlador
public class PedidoControlador {
    private final SujetoNotificacionPedido sujetoNotificacion;

    public PedidoControlador(SujetoNotificacionPedido sujetoNotificacion) {
        this.sujetoNotificacion = sujetoNotificacion;
    }

    // El controlador recibe la orden y notifica
    public void procesarCambioEstado(String codigoPedido, String mesa, String estadoAnterior, String estadoNuevo) {
        System.out.println("\n--- Controlador: Procesando cambio de estado ---");

        // Como el Pedido del Integrante 3 no está aún, simulamos la acción directamente
        // y le decimos al Sujeto (tu clase) que notifique a todos.
        sujetoNotificacion.notificarTodos(codigoPedido, mesa, estadoAnterior, estadoNuevo);
    }
}