package notificaciones;

// Patrón Observer – Observador Concreto (la cocina solo reacciona cuando el pedido entra a preparación)
public class CocinaObservador implements ObservadorPedido {
    private final String estacionCocina;

    public CocinaObservador(String estacionCocina) {
        this.estacionCocina = estacionCocina;
    }

    @Override
    public void actualizar(String codigoPedido, String mesa, String estadoAnterior, String estadoNuevo) {
        if ("en preparacion".equalsIgnoreCase(estadoNuevo)) {
            System.out.println("[Cocina - " + estacionCocina + "] Pedido " + codigoPedido
                    + " (" + mesa + ") pasó de '" + estadoAnterior + "' a '" + estadoNuevo
                    + "'. Encender la cocina y preparar los platos.");
        }
    }
}
