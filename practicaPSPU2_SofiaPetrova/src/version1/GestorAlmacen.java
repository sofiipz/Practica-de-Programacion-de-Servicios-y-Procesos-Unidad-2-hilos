package version1;

import java.util.Random;

public class GestorAlmacen implements Runnable {

    private final ColaPedido colaPedido;
    private final String nombre;
    private Random random = new Random();

    public GestorAlmacen(String nombre, ColaPedido colaPedido) {
        this.colaPedido = colaPedido;
        this.nombre = nombre;
    }

    @Override
    public void run() {

        while (true) {
            try {
                Pedido pedido = colaPedido.retirar();
                if (pedido.getEstado().equals("PENDIENTE")) {

                    pedido.setEstado("PROCESANDO");
                    System.out.println("  " + nombre + " PROCESANDO: " + pedido.getProducto());

                    Thread.sleep(1000 + random.nextInt(2000));

                    colaPedido.añadir(pedido);

                } else {
                    colaPedido.añadir(pedido);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
