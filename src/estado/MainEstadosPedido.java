
package estado;

import modelo.Pedido;

public class MainEstadosPedido {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("PIC-101", "Mesa 04 - Patio Arequipeño", "Valeria Mamani");

        pedido.agregarPrecioItem(28.00);
        pedido.agregarPrecioItem(6.50);

        System.out.println("Cliente: " + pedido.getCliente() + " | " + pedido.getMesa());
        System.out.printf("Subtotal: S/ %.2f | Total (con IGV): S/ %.2f%n",
                pedido.calcularSubtotal(), pedido.calcularTotalConIgv());
        System.out.println("Estado inicial: " + pedido.getEstadoNombre());

        pedido.entregar();

        pedido.preparar();
        pedido.marcarListo();
        pedido.entregar();
        System.out.println("Estado final: " + pedido.getEstadoNombre());
    }
}