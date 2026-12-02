package controlador;

import controlador.PedidoControlador;
import notificaciones.ClienteObservador;
import notificaciones.CocinaObservador;
import notificaciones.SujetoNotificacionPedido;

public class MainAvisosYControlador {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBA ===");

        // 1. Instanciamos el Sujeto (El que avisa)
        SujetoNotificacionPedido sujeto = new SujetoNotificacionPedido();

        // 2. Instanciamos los Observadores (Los que reciben el aviso)
        CocinaObservador cocina = new CocinaObservador("Parrilla Central");
        ClienteObservador cliente = new ClienteObservador("Kevin");

        // 3. Los suscribimos al Sujeto
        sujeto.suscribir(cocina);
        sujeto.suscribir(cliente);

        // 4. Instanciamos el Controlador
        PedidoControlador controlador = new PedidoControlador(sujeto);

        // 5. Simulamos las llamadas del usuario al controlador
        // Imagina que el pedido pasa de "pendiente" a "en preparacion"
        controlador.procesarCambioEstado("PED-001", "Mesa 4", "pendiente", "en preparacion");

        // Ahora pasa a "listo"
        controlador.procesarCambioEstado("PED-001", "Mesa 4", "en preparacion", "listo");

        // Ahora a "entregado"
        controlador.procesarCambioEstado("PED-001", "Mesa 4", "listo", "entregado");
    }
}