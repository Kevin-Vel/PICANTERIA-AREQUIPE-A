package notificaciones;

// Patrón Observer – Observador Concreto
public class ClienteObservador implements ObservadorPedido {
    private final String nombreCliente;

    public ClienteObservador(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    @Override
    public void actualizar(String codigoPedido, String mesa, String estadoAnterior, String estadoNuevo) {
        // El cliente solo quiere saber cuando está listo o entregado
        if ("listo".equalsIgnoreCase(estadoNuevo) || "entregado".equalsIgnoreCase(estadoNuevo)) {
            System.out.println("[Cliente " + nombreCliente + "] Tu pedido " + codigoPedido
                    + " (" + mesa + ") cambió de '" + estadoAnterior + "' a '" + estadoNuevo + "'.");
        } else {
            System.out.println("[Cliente " + nombreCliente + "] Tu pedido " + codigoPedido
                    + " está en: " + estadoNuevo);
        }
    }
}
