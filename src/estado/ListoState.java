// Patrón State – Estado Concreto (SRP: solo gestiona lo que ocurre cuando está Listo)
package estado;

import modelo.Pedido;

public class ListoState implements EstadoPedido {
    @Override
    public void preparar(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " ya está LISTO para ser entregado.");
    }

    @Override
    public void marcarListo(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " ya figura como LISTO.");
    }

    @Override
    public void entregar(Pedido pedido) {
        pedido.setEstadoActual(new EntregadoState());
        System.out.println("[STATE] Pedido #" + pedido.getCodigo()
                + " (" + pedido.getMesa() + ") pasó de LISTO a ENTREGADO.");
    }

    @Override
    public String getNombreEstado() {
        return "LISTO";
    }
}