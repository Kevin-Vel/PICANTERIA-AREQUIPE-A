// Patrón State
package estado;

import modelo.Pedido;

public interface EstadoPedido {
    void preparar(Pedido pedido);
    void marcarListo(Pedido pedido);
    void entregar(Pedido pedido);
    String getNombreEstado();
}