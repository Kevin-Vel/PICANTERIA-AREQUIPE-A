package facade;

import config.ConfiguracionPicanteria;
import extras.ChichaGuinapo;
import extras.Llatan;
import extras.PapaPastel;
import extras.QuesoExtra;
import platos.Plato;
import platos.PlatoFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.UnaryOperator;

/**
 * Fachada que simplifica el flujo de pedido: el cliente (main/controlador)
 * solo pide "un plato con estos extras" y la fachada coordina Factory,
 * Decorator y Singleton por dentro.
 * SOLID Abierto/Cerrado: nuevos extras se registran con registrarExtra()
 * sin modificar esta clase.
 */
// Patrón Facade - Fachada
public class PicanteriaFacade {

    private static final Map<String, UnaryOperator<Plato>> EXTRAS = new HashMap<>();

    static {
        registrarExtra("papa", PapaPastel::new);
        registrarExtra("queso", QuesoExtra::new);
        registrarExtra("chicha", ChichaGuinapo::new);
        registrarExtra("llatan", Llatan::new);
    }

    private final ConfiguracionPicanteria config = ConfiguracionPicanteria.getInstance();

    public static void registrarExtra(String tipo, UnaryOperator<Plato> decorador) {
        EXTRAS.put(tipo.toLowerCase(), decorador);
    }

    /** Crea el plato base (Factory) y le envuelve los extras pedidos (Decorator). */
    public Plato armarPlato(String tipoPlato, String... extras) {
        Plato plato = PlatoFactory.crearPlato(tipoPlato);
        for (String extra : extras) {
            UnaryOperator<Plato> decorador = EXTRAS.get(extra.toLowerCase());
            if (decorador == null) {
                throw new IllegalArgumentException("Extra no existe: " + extra);
            }
            plato = decorador.apply(plato);
        }
        return plato;
    }

    public double calcularIgv(Plato plato) {
        return plato.getPrecio() * config.getIgv();
    }

    public double calcularTotal(Plato plato) {
        return plato.getPrecio() + calcularIgv(plato);
    }

    /** Un solo paso: arma el plato y devuelve el resumen listo para mostrar. */
    public String pedir(String tipoPlato, String... extras) {
        Plato plato = armarPlato(tipoPlato, extras);
        String m = config.getMoneda();
        return String.format(
                "%s (%s)%n  Plato: %s%n  Subtotal: %s %.2f%n  IGV (%d%%): %s %.2f%n  TOTAL: %s %.2f",
                config.getNombre(), config.getLocal(),
                plato.getNombre(),
                m, plato.getPrecio(),
                (int) Math.round(config.getIgv() * 100), m, calcularIgv(plato),
                m, calcularTotal(plato));
    }
}
