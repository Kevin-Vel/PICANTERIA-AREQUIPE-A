package controlador;

import modelo.Pedido;
import notificaciones.ClienteObservador;
import notificaciones.CocinaObservador;
import notificaciones.SujetoNotificacionPedido;

/**
 * Main de prueba del Integrante 4: Observer + Controlador.
 */
public class MainAvisosYControlador {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBA ===");

        // 1. Sujeto (el que avisa)
        SujetoNotificacionPedido sujeto = new SujetoNotificacionPedido();

        // 2. Observadores (los que reciben el aviso) y suscripción
        sujeto.suscribir(new CocinaObservador("Parrilla Central"));
        sujeto.suscribir(new ClienteObservador("Kevin"));

        // 3. Controlador
        PedidoControlador controlador = new PedidoControlador(sujeto);

        // 4. Avisos directos (sin Pedido)
        System.out.println("\n>>> Avisos directos");
        controlador.procesarCambioEstado("PED-001", "Mesa 4", "pendiente", "en preparacion");
        controlador.procesarCambioEstado("PED-001", "Mesa 4", "en preparacion", "listo");
        controlador.procesarCambioEstado("PED-001", "Mesa 4", "listo", "entregado");

        // 5. El controlador moviendo un Pedido real (State + Observer)
        System.out.println("\n>>> Con un Pedido real");
        Pedido pedido = new Pedido("PED-002", "Mesa 7", "Kevin");
        pedido.agregarPrecioItem(18.00);
        controlador.preparar(pedido);
        controlador.marcarListo(pedido);
        controlador.entregar(pedido);
        controlador.entregar(pedido); // ya entregado: no hay aviso nuevo
    }
}
