package notificaciones;

public class CocinaObservador implements ObservadorPedido{
    private final String estacionCocina;
    public CocinaObservador (String estacionCocina) {
        this.estacionCocina=estacionCocina;
    }
     @Override
    public void actualizar (String codigoPedido, String mesa, String estadoAnterior, String estadoNuevo){
        if ("en preparacion" .equalsIgnoreCase(estadoNuevo)) {
            System.out.println(" cosina" + estacionCocina + "pedido" + codigoPedido + mesa + "paso de" + estadoAnterior + estadoNuevo+ "encender la cosina y preaprar lo platos");

         }
     }
}
