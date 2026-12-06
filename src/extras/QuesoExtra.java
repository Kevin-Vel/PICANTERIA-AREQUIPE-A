package extras;

import platos.Plato;

/**
 * Decorador concreto: Queso extra.
 */
// Patrón Decorator - Decorador concreto
public class QuesoExtra extends PlatoDecorator {

    public QuesoExtra(Plato plato) {
        super(plato, "Queso", 3.00);
    }
}
