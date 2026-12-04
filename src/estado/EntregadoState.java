// Patrón State – Estado Concreto (SRP: estado final del ciclo del pedido)
package estado;

import modelo.Pedido;

public class EntregadoState implements EstadoPedido {
    @Override
    public void preparar(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " ya fue ENTREGADO; no puede volver a cocina.");
    }

    @Override
    public void marcarListo(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " ya fue ENTREGADO.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " ya se encuentra ENTREGADO.");
    }

    @Override
    public String getNombreEstado() {
        return "ENTREGADO";
    }
}