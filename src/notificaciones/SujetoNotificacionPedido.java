package notificaciones;
import java.util.ArrayList;
import java.util.List;

public class SujetoNotificacionPedido {
    private final List<ObservadorPedido> observadores = new ArrayList<>();
    public void suscribir(ObservadorPedido observador){
        if(observador != null && !observadores.contains(observador)) {
        observadores.add(observador);
        }
    }
    public void desuscribir(ObservadorPedido observador){
        observadores.remove(observador);
    }
    public void notificarTodos(String codigoPedido, String mesa, String estadoAnterior, String estadoNuevo){
        for (ObservadorPedido observador: observadores) {
            observador.actualizar(codigoPedido, mesa, estadoAnterior,estadoNuevo);
        }
    }
}
