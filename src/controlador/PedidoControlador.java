package controlador;

import modelo.Pedido;
import notificaciones.SujetoNotificacionPedido;

import java.util.function.Consumer;

// GRASP – Controlador: recibe las acciones del usuario, las aplica al Pedido (State)
// y avisa a los observadores (Observer) solo si el estado realmente cambió.
public class PedidoControlador {
    private final SujetoNotificacionPedido sujetoNotificacion;

    public PedidoControlador(SujetoNotificacionPedido sujetoNotificacion) {
        this.sujetoNotificacion = sujetoNotificacion;
    }

    public void preparar(Pedido pedido) {
        cambiarEstado(pedido, Pedido::preparar);
    }

    public void marcarListo(Pedido pedido) {
        cambiarEstado(pedido, Pedido::marcarListo);
    }

    public void entregar(Pedido pedido) {
        cambiarEstado(pedido, Pedido::entregar);
    }

    private void cambiarEstado(Pedido pedido, Consumer<Pedido> accion) {
        String anterior = pedido.getEstadoNombre();
        accion.accept(pedido);
        String nuevo = pedido.getEstadoNombre();
        if (!anterior.equals(nuevo)) {
            procesarCambioEstado(pedido.getCodigo(), pedido.getMesa(),
                    traducir(anterior), traducir(nuevo));
        }
    }

    // Notifica a todos los observadores (también sirve para pruebas sin Pedido)
    public void procesarCambioEstado(String codigoPedido, String mesa, String estadoAnterior, String estadoNuevo) {
        System.out.println("\n--- Controlador: Procesando cambio de estado ---");
        sujetoNotificacion.notificarTodos(codigoPedido, mesa, estadoAnterior, estadoNuevo);
    }

    // Los observadores usan textos en minúscula ("en preparacion"); el State usa EN_COCINA, etc.
    private String traducir(String estado) {
        switch (estado) {
            case "PENDIENTE": return "pendiente";
            case "EN_COCINA": return "en preparacion";
            case "LISTO":     return "listo";
            case "ENTREGADO": return "entregado";
            default:          return estado.toLowerCase();
        }
    }
}
