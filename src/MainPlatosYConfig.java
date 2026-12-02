import config.ConfiguracionPicanteria;
import platos.Plato;
import platos.PlatoFactory;
/**
 * Main de prueba del Integrante 1: Singleton + Factory Method.
 */
public class MainPlatosYConfig {

    public static void main(String[] args) {
        // 1. Prueba del Singleton: ambas referencias deben ser la misma instancia
        ConfiguracionPicanteria config1 = ConfiguracionPicanteria.getInstance();
        ConfiguracionPicanteria config2 = ConfiguracionPicanteria.getInstance();
        System.out.println("¿Misma instancia? " + (config1 == config2));
        System.out.println(config1.getNombre() + " | " + config1.getLocal()
                + " | IGV " + (int) (config1.getIgv() * 100) + "% | Moneda " + config1.getMoneda());

        // 2. Prueba del Factory Method: crear platos sin usar new de clases concretas
        System.out.println("\n--- Carta ---");
        for (String tipo : new String[]{"rocoto", "chupe", "adobo"}) {
            Plato plato = PlatoFactory.crearPlato(tipo);
            double conIgv = plato.getPrecio() * (1 + config1.getIgv());
            System.out.printf("%s | con IGV: %s %.2f%n", plato, config1.getMoneda(), conIgv);
        }

        // 3. Abierto/Cerrado: agregar un plato nuevo sin tocar PlatoFactory
        PlatoFactory.registrar("ceviche", () -> new Plato("Ceviche", 28.00) { });
        System.out.println("\nPlato nuevo registrado: " + PlatoFactory.crearPlato("ceviche"));
    }
}