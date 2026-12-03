import extras.ChichaGuinapo;
import extras.PapaPastel;
import extras.QuesoExtra;
import facade.PicanteriaFacade;
import platos.Plato;
import platos.PlatoFactory;

/**
 * Main de prueba del Integrante 2: Decorator + Facade.
 */
public class MainExtrasYFachada {

    public static void main(String[] args) {
        // 1. Decorator: envolver un plato con extras manualmente
        System.out.println("--- Decorator ---");
        Plato rocoto = PlatoFactory.crearPlato("rocoto");
        System.out.println("Base:      " + rocoto);
        rocoto = new QuesoExtra(rocoto);
        System.out.println("+ Queso:   " + rocoto);
        rocoto = new PapaPastel(rocoto);
        System.out.println("+ Papa:    " + rocoto);
        rocoto = new ChichaGuinapo(rocoto);
        System.out.println("+ Chicha:  " + rocoto);

        // 2. Facade: el flujo completo en una sola llamada
        System.out.println("\n--- Facade ---");
        PicanteriaFacade fachada = new PicanteriaFacade();
        System.out.println(fachada.pedir("chupe", "queso", "chicha"));
        System.out.println();
        System.out.println(fachada.pedir("adobo", "papa", "llatan"));

        // 3. Abierto/Cerrado: nuevo extra sin modificar clases existentes
        System.out.println("\n--- Extra nuevo (Abierto/Cerrado) ---");
        PicanteriaFacade.registrarExtra("rocoto-extra", p -> new QuesoExtra(new PapaPastel(p)));
        System.out.println(fachada.armarPlato("adobo", "rocoto-extra"));
    }
}
