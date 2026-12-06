package extras;

import platos.Plato;

/**
 * Decorador concreto: Llatán (ají arequipeño).
 */
// Patrón Decorator - Decorador concreto
public class Llatan extends PlatoDecorator {

    public Llatan(Plato plato) {
        super(plato, "Llatán", 2.50);
    }
}
