package extras;

import platos.Plato;

/**
 * Decorator base: es un Plato que envuelve a otro Plato.
 * Los extras heredan de esta clase y solo agregan su nombre y precio.
 * SOLID Abierto/Cerrado: se pueden crear extras nuevos sin modificar
 * Plato ni los extras existentes.
 */
// Patrón Decorator - Decorador abstracto
public abstract class PlatoDecorator extends Plato {

    protected final Plato platoEnvuelto;
    private final String nombreExtra;
    private final double precioExtra;

    protected PlatoDecorator(Plato platoEnvuelto, String nombreExtra, double precioExtra) {
        super(platoEnvuelto.getNombre(), platoEnvuelto.getPrecio());
        this.platoEnvuelto = platoEnvuelto;
        this.nombreExtra = nombreExtra;
        this.precioExtra = precioExtra;
    }

    @Override
    public String getNombre() {
        return platoEnvuelto.getNombre() + " + " + nombreExtra;
    }

    @Override
    public double getPrecio() {
        return platoEnvuelto.getPrecio() + precioExtra;
    }

    @Override
    public String toString() {
        return String.format("%s - S/ %.2f", getNombre(), getPrecio());
    }
}
