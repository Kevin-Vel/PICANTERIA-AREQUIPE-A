package app;


import config.ConfiguracionPicanteria;
import controlador.PedidoControlador;
import facade.PicanteriaFacade;
import modelo.Pedido;
import notificaciones.ClienteObservador;
import notificaciones.CocinaObservador;
import notificaciones.SujetoNotificacionPedido;
import platos.Plato;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main avanzado: menú interactivo para rellenar los datos desde la consola.
 * Usa los mismos 6 patrones del proyecto:
 *  Singleton (config), Factory + Decorator + Facade (armar platos),
 *  State (estados del pedido) y Observer (avisos a cocina y cliente),
 *  con PedidoControlador (GRASP Controlador).
 */
public class Main_Avanzado {

    private static final String[] PLATOS = {"rocoto", "chupe", "adobo"};
    private static final String[] EXTRAS = {"papa", "queso", "chicha", "llatan"};

    private static final Scanner in = new Scanner(System.in);
    private static final PicanteriaFacade fachada = new PicanteriaFacade();
    private static final ConfiguracionPicanteria config = ConfiguracionPicanteria.getInstance();
    private static final Map<String, Orden> ordenes = new LinkedHashMap<>();
    private static Orden activa = null;

    /** Un pedido junto con su detalle y su propio sujeto de notificaciones. */
    private static class Orden {
        final Pedido pedido;
        final PedidoControlador controlador;
        final List<String> detalle = new ArrayList<>();

        Orden(Pedido pedido, PedidoControlador controlador) {
            this.pedido = pedido;
            this.controlador = controlador;
        }
    }

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ", 0, 9);
            System.out.println();
            switch (opcion) {
                case 1: nuevoPedido(); break;
                case 2: agregarPlato(); break;
                case 3: verPedido(); break;
                case 4: moverPedido(4); break;
                case 5: moverPedido(5); break;
                case 6: moverPedido(6); break;
                case 7: emitirBoleta(); break;
                case 8: cambiarPedido(); break;
                case 9: verConfiguracion(); break;
                default: System.out.println("¡Hasta pronto!");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n========== " + config.getNombre().toUpperCase() + " - MENÚ AVANZADO ==========");
        if (activa == null) {
            System.out.println("Pedido activo: ninguno");
        } else {
            System.out.println("Pedido activo: " + activa.pedido.getCodigo() + " (" + activa.pedido.getMesa()
                    + " - " + activa.pedido.getCliente() + ") [" + activa.pedido.getEstadoNombre() + "]");
        }
        System.out.println(" 1. Nuevo pedido");
        System.out.println(" 2. Agregar plato (con extras)");
        System.out.println(" 3. Ver pedido");
        System.out.println(" 4. Pasar a cocina");
        System.out.println(" 5. Marcar listo");
        System.out.println(" 6. Entregar");
        System.out.println(" 7. Emitir boleta");
        System.out.println(" 8. Cambiar de pedido");
        System.out.println(" 9. Ver configuración de la picantería");
        System.out.println(" 0. Salir");
    }

    private static void nuevoPedido() {
        String codigo = leerTexto("Código del pedido (Enter = automático): ", true);
        if (codigo.isEmpty()) {
            codigo = "PIC-" + (101 + ordenes.size());
        }
        if (ordenes.containsKey(codigo)) {
            System.out.println("Ya existe un pedido con el código " + codigo + ".");
            return;
        }
        String mesa = leerTexto("Mesa (ej. Mesa 4): ", false);
        String cliente = leerTexto("Nombre del cliente: ", false);
        String estacion = leerTexto("Estación de cocina (Enter = Cocina Central): ", true);
        if (estacion.isEmpty()) {
            estacion = "Cocina Central";
        }

        Pedido pedido = new Pedido(codigo, mesa, cliente);
        SujetoNotificacionPedido sujeto = new SujetoNotificacionPedido();
        sujeto.suscribir(new CocinaObservador(estacion));
        sujeto.suscribir(new ClienteObservador(cliente));

        activa = new Orden(pedido, new PedidoControlador(sujeto));
        ordenes.put(codigo, activa);
        System.out.println("Pedido " + codigo + " creado y activo. Estado: " + pedido.getEstadoNombre());
    }

    private static void agregarPlato() {
        if (!hayActiva()) return;
        String m = config.getMoneda();

        System.out.println("Platos disponibles:");
        for (int i = 0; i < PLATOS.length; i++) {
            Plato p = fachada.armarPlato(PLATOS[i]);
            System.out.printf(" %d. %s - %s %.2f%n", i + 1, p.getNombre(), m, p.getPrecio());
        }
        int num = leerEntero("Plato (número): ", 1, PLATOS.length);
        String tipo = PLATOS[num - 1];

        System.out.println("Extras disponibles (escríbelos separados por coma, Enter = ninguno):");
        for (String e : EXTRAS) {
            double extra = fachada.armarPlato(tipo, e).getPrecio() - fachada.armarPlato(tipo).getPrecio();
            System.out.printf(" - %s (+%s %.2f)%n", e, m, extra);
        }
        String linea = leerTexto("Extras: ", true);
        String[] extras = linea.isEmpty() ? new String[0] : linea.split("\\s*,\\s*");
        int cantidad = leerEntero("Cantidad: ", 1, 20);

        try {
            Plato plato = fachada.armarPlato(tipo, extras);   // Factory + Decorator + Facade
            for (int i = 0; i < cantidad; i++) {
                activa.pedido.agregarPrecioItem(plato.getPrecio());
            }
            activa.detalle.add(String.format("%d x %s - %s %.2f c/u", cantidad, plato.getNombre(), m, plato.getPrecio()));
            System.out.println("Agregado: " + cantidad + " x " + plato);
        } catch (IllegalArgumentException ex) {
            System.out.println("No se agregó nada. " + ex.getMessage());
        }
    }

    private static void verPedido() {
        if (!hayActiva()) return;
        String m = config.getMoneda();
        Pedido p = activa.pedido;
        System.out.println("Pedido " + p.getCodigo() + " | " + p.getMesa() + " | Cliente: " + p.getCliente());
        System.out.println("Estado: " + p.getEstadoNombre());
        if (activa.detalle.isEmpty()) {
            System.out.println("(sin platos todavía)");
        } else {
            activa.detalle.forEach(d -> System.out.println(" - " + d));
        }
        System.out.printf("Subtotal: %s %.2f | Total con IGV: %s %.2f%n",
                m, p.calcularSubtotal(), m, p.calcularTotalConIgv());
    }

    /** 4 = preparar, 5 = marcar listo, 6 = entregar (siempre por el controlador). */
    private static void moverPedido(int accion) {
        if (!hayActiva()) return;
        if (activa.detalle.isEmpty()) {
            System.out.println("Agrega al menos un plato antes de cambiar el estado.");
            return;
        }
        if (accion == 4) activa.controlador.preparar(activa.pedido);
        if (accion == 5) activa.controlador.marcarListo(activa.pedido);
        if (accion == 6) activa.controlador.entregar(activa.pedido);
        System.out.println("Estado actual: " + activa.pedido.getEstadoNombre());
    }

    private static void emitirBoleta() {
        if (!hayActiva()) return;
        if (activa.detalle.isEmpty()) {
            System.out.println("El pedido no tiene platos.");
            return;
        }
        String m = config.getMoneda();
        Pedido p = activa.pedido;
        double subtotal = p.calcularSubtotal();
        double total = p.calcularTotalConIgv();
        System.out.println("==============================================");
        System.out.println(" " + config.getNombre() + " - " + config.getLocal());
        System.out.println(" BOLETA | Pedido " + p.getCodigo() + " | " + p.getMesa());
        System.out.println(" Cliente: " + p.getCliente());
        System.out.println("----------------------------------------------");
        activa.detalle.forEach(d -> System.out.println(" " + d));
        System.out.println("----------------------------------------------");
        System.out.printf(" Subtotal: %s %.2f%n", m, subtotal);
        System.out.printf(" IGV (%d%%): %s %.2f%n", (int) Math.round(config.getIgv() * 100), m, total - subtotal);
        System.out.printf(" TOTAL: %s %.2f%n", m, total);
        System.out.println("==============================================");
    }

    private static void cambiarPedido() {
        if (ordenes.isEmpty()) {
            System.out.println("Todavía no hay pedidos. Crea uno con la opción 1.");
            return;
        }
        System.out.println("Pedidos registrados:");
        ordenes.forEach((cod, o) -> System.out.println(" - " + cod + " (" + o.pedido.getMesa() + ", "
                + o.pedido.getCliente() + ") [" + o.pedido.getEstadoNombre() + "]"));
        String codigo = leerTexto("Código del pedido: ", false);
        Orden o = ordenes.get(codigo);
        if (o == null) {
            System.out.println("No existe ese pedido.");
        } else {
            activa = o;
            System.out.println("Pedido activo: " + codigo);
        }
    }

    private static void verConfiguracion() {
        System.out.println(config.getNombre() + " - " + config.getLocal());
        System.out.printf("IGV: %d%% | Moneda: %s%n", (int) Math.round(config.getIgv() * 100), config.getMoneda());
    }

    private static boolean hayActiva() {
        if (activa == null) {
            System.out.println("Primero crea un pedido con la opción 1.");
            return false;
        }
        return true;
    }

    private static String leerTexto(String mensaje, boolean permitirVacio) {
        while (true) {
            System.out.print(mensaje);
            if (!in.hasNextLine()) return "";
            String s = in.nextLine().trim();
            if (!s.isEmpty() || permitirVacio) return s;
            System.out.println("Este dato es obligatorio.");
        }
    }

    private static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            if (!in.hasNextLine()) return 0;
            try {
                int n = Integer.parseInt(in.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignorado) {
            }
            System.out.println("Escribe un número entre " + min + " y " + max + ".");
        }
    }
}