// Patrón State – Estado Concreto (SRP: solo gestiona lo que ocurre cuando está Pendiente)
package estado;

import modelo.Pedido;

public class PendienteState implements EstadoPedido {
    @Override
    public void preparar(Pedido pedido) {
        pedido.setEstadoActual(new EnCocinaState());
        System.out.println("[STATE] Pedido #" + pedido.getCodigo()
                + " (" + pedido.getMesa() + ") pasó de PENDIENTE a EN_COCINA.");
    }

    @Override
    public void marcarListo(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " aún está PENDIENTE: primero debe pasar a cocina.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " aún está PENDIENTE: no se puede entregar sin preparar.");
    }

    @Override
    public String getNombreEstado() {
        return "PENDIENTE";
    }
}