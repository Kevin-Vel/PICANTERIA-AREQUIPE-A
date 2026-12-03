package extras;

import platos.Plato;

/**
 * Decorador concreto: Papa Pastel.
 */
// Patrón Decorator - Decorador concreto
public class PapaPastel extends PlatoDecorator {

    public PapaPastel(Plato plato) {
        super(plato, "Papa Pastel", 4.00);
    }
}
