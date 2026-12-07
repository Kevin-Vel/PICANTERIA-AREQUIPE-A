package app;

import config.ConfiguracionPicanteria;
import controlador.PedidoControlador;
import facade.PicanteriaFacade;
import modelo.Pedido;
import notificaciones.ClienteObservador;
import notificaciones.CocinaObservador;
import notificaciones.SujetoNotificacionPedido;
import platos.Plato;

/**
 * Main general: integra los 6 patrones del proyecto.
 *
 *  1. Singleton        -> ConfiguracionPicanteria (nombre, local, IGV, moneda)
 *  2. Factory Method   -> PlatoFactory (la usa la fachada por dentro)
 *  3. Decorator        -> extras (papa pastel, queso, chicha de guiñapo, llatán)
 *  4. Facade           -> PicanteriaFacade (arma el plato con sus extras)
 *  5. State            -> Pedido (PENDIENTE -> EN_COCINA -> LISTO -> ENTREGADO)
 *  6. Observer         -> Cocina y Cliente reciben avisos de cada cambio
 *
 *  GRASP: Creador (fábrica), Experto en información (Pedido calcula su total),
 *         Controlador (PedidoControlador coordina las acciones).
 */
public class Main_prueba {

    public static void main(String[] args) {

        // 1) SINGLETON: configuración única de la picantería
        ConfiguracionPicanteria config = ConfiguracionPicanteria.getInstance();
        String moneda = config.getMoneda();
        System.out.println("==============================================");
        System.out.println(" " + config.getNombre() + " - " + config.getLocal());
        System.out.printf(" IGV: %d%% | Moneda: %s%n",
                (int) Math.round(config.getIgv() * 100), moneda);
        System.out.println("==============================================");

        // 2) FACTORY + DECORATOR + FACADE: armar los platos del cliente
        PicanteriaFacade fachada = new PicanteriaFacade();
        Plato plato1 = fachada.armarPlato("chupe", "queso", "chicha");
        Plato plato2 = fachada.armarPlato("rocoto", "papa");

        System.out.println("\n--- Platos armados (Factory + Decorator + Facade) ---");
        System.out.println("1) " + plato1);
        System.out.println("2) " + plato2);

        // 3) PEDIDO: el pedido calcula su propio total (GRASP Experto)
        Pedido pedido = new Pedido("PIC-101", "Mesa 4", "Valeria Mamani");
        pedido.agregarPrecioItem(plato1.getPrecio());
        pedido.agregarPrecioItem(plato2.getPrecio());

        System.out.println("\n--- Pedido " + pedido.getCodigo() + " ---");
        System.out.println("Cliente: " + pedido.getCliente() + " | " + pedido.getMesa());
        System.out.printf("Subtotal: %s %.2f | Total con IGV: %s %.2f%n",
                moneda, pedido.calcularSubtotal(), moneda, pedido.calcularTotalConIgv());
        System.out.println("Estado inicial: " + pedido.getEstadoNombre());

        // 4) OBSERVER + CONTROLADOR: suscribir a cocina y cliente
        SujetoNotificacionPedido sujeto = new SujetoNotificacionPedido();
        sujeto.suscribir(new CocinaObservador("Parrilla Central"));
        sujeto.suscribir(new ClienteObservador(pedido.getCliente()));
        PedidoControlador controlador = new PedidoControlador(sujeto);

        // 5) STATE + OBSERVER: el controlador mueve el pedido y avisa en cada cambio
        System.out.println("\n--- Flujo del pedido (State + Observer) ---");

        System.out.println("\n> Intento entregar sin preparar:");
        controlador.entregar(pedido); // PENDIENTE lo rechaza, no hay aviso

        System.out.println("\n> Pasar a cocina:");
        controlador.preparar(pedido);

        System.out.println("\n> Marcar listo:");
        controlador.marcarListo(pedido);

        System.out.println("\n> Entregar:");
        controlador.entregar(pedido);

        System.out.println("\nEstado final: " + pedido.getEstadoNombre());

        // 6) FACADE: boleta de un solo paso
        System.out.println("\n--- Boleta (Facade) ---");
        System.out.println(fachada.pedir("adobo", "papa", "llatan"));
    }
}
