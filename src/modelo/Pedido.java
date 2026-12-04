// GRASP – Experto en información (calcula su propio total con sus datos y constante de IGV)
package modelo;

import estado.EstadoPedido;
import estado.PendienteState;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static final double IGV_PERU = 0.18;

    private final String codigo;
    private final String mesa;
    private final String cliente;
    private final List<Double> preciosItems = new ArrayList<>();
    private EstadoPedido estadoActual;

    public Pedido(String codigo, String mesa, String cliente) {
        this.codigo = codigo;
        this.mesa = mesa;
        this.cliente = cliente;
        this.estadoActual = new PendienteState();
    }

    public void agregarPrecioItem(double precio) {
        if (precio > 0) {
            preciosItems.add(precio);
        }
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (double precio : preciosItems) {
            subtotal += precio;
        }
        return subtotal;
    }

    public double calcularTotalConIgv() {
        double subtotal = calcularSubtotal();
        return subtotal + (subtotal * IGV_PERU);
    }

    public void preparar() {
        estadoActual.preparar(this);
    }

    public void marcarListo() {
        estadoActual.marcarListo(this);
    }

    public void entregar() {
        estadoActual.entregar(this);
    }

    public void setEstadoActual(EstadoPedido nuevoEstado) {
        this.estadoActual = nuevoEstado;
    }

    public String getEstadoNombre() {
        return estadoActual.getNombreEstado();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getMesa() {
        return mesa;
    }

    public String getCliente() {
        return cliente;
    }
}