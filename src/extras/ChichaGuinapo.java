package extras;

import platos.Plato;

/**
 * Decorador concreto: Chicha de Guiñapo.
 */
// Patrón Decorator - Decorador concreto
public class ChichaGuinapo extends PlatoDecorator {

    public ChichaGuinapo(Plato plato) {
        super(plato, "Chicha de Guiñapo", 6.00);
    }
}
