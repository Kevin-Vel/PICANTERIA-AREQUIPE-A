package notificaciones;

public interface ObservadorPedido {
    void actualizar(String codigoPedido, String mesa, String estadoAnterior, String estadoNuevo);
}
