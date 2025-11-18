package version2;

import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class GestorAlmacen implements Runnable {

    private final BlockingQueue<Pedido> colaPedido;
    private final String nombre;
    private final Random random = new Random();

    public GestorAlmacen(String nombre, BlockingQueue<Pedido> colaPedido) {
        this.colaPedido = colaPedido;
        this.nombre = nombre;
    }

    @Override
    public void run() {

        while (true) {
            try {
                Pedido pedido = colaPedido.take();

                if (pedido.getEstado().equals("PENDIENTE")) {

                    pedido.setEstado("PROCESANDO");
                    System.out.println("  " + nombre + " PROCESANDO: " + pedido.getProducto());

                    Thread.sleep(1000 + random.nextInt(2000));

                    colaPedido.put(pedido);

                } else {
                    colaPedido.put(pedido);
                    Thread.sleep(100);

                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
