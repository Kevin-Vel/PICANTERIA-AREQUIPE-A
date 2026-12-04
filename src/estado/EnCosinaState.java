// Patrón State – Estado Concreto (SRP: solo gestiona lo que ocurre cuando está En Cocina)
package estado;

import modelo.Pedido;

public class EnCocinaState implements EstadoPedido {
    @Override
    public void preparar(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " ya se encuentra EN_COCINA.");
    }

    @Override
    public void marcarListo(Pedido pedido) {
        pedido.setEstadoActual(new ListoState());
        System.out.println("[STATE] Pedido #" + pedido.getCodigo()
                + " (" + pedido.getMesa() + ") pasó de EN_COCINA a LISTO.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("[AVISO] Pedido #" + pedido.getCodigo()
                + " está EN_COCINA: espere a que esté LISTO para entregar.");
    }

    @Override
    public String getNombreEstado() {
        return "EN_COCINA";
    }
}