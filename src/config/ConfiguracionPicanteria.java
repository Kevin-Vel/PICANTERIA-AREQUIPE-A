/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
/**
 * Configuración única de la picantería: nombre, local, IGV y moneda.
 * Constructor privado + getInstance() garantizan una sola instancia.
 */
// Patrón Singleton - Instancia Única
public class ConfiguracionPicanteria {

    private static ConfiguracionPicanteria instancia;

    private final String nombre;
    private final String local;
    private final double igv;
    private final String moneda;

    private ConfiguracionPicanteria() {
        this.nombre = "Picantería Arequipeña";
        this.local = "Arequipa, Perú";
        this.igv = 0.18;
        this.moneda = "S/";
    }

    public static synchronized ConfiguracionPicanteria getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracionPicanteria();
        }
        return instancia;
    }

    public String getNombre() {
        return nombre;
    }

    public String getLocal() {
        return local;
    }

    public double getIgv() {
        return igv;
    }

    public String getMoneda() {
        return moneda;
    }
}