/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package platos;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Fábrica de platos.
 * GRASP Creador: esta clase es la responsable de crear los objetos Plato.
 * SOLID Abierto/Cerrado: se pueden registrar platos nuevos con registrar()
 * sin modificar el código existente de la fábrica.
 */
// Patrón Factory Method - Creador Concreto
public class PlatoFactory {

    private static final Map<String, Supplier<Plato>> CREADORES = new HashMap<>();

    static {
        registrar("rocoto", RocotoRelleno::new);
        registrar("chupe", ChupeCamarones::new);
        registrar("adobo", AdoboArequipeno::new);
    }

    private PlatoFactory() {
        // Clase utilitaria: no se instancia
    }

    public static void registrar(String tipo, Supplier<Plato> creador) {
        CREADORES.put(tipo.toLowerCase(), creador);
    }

    public static Plato crearPlato(String tipo) {
        Supplier<Plato> creador = CREADORES.get(tipo.toLowerCase());
        if (creador == null) {
            throw new IllegalArgumentException("Plato no existe: " + tipo);
        }
        return creador.get();
    }
}
