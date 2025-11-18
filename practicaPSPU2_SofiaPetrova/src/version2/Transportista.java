package version2;

import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class Transportista implements Runnable {

    private final BlockingQueue<Pedido> colaPedido;
    private final String nombre;
    private final Random random = new Random();

    public Transportista(String nombre, BlockingQueue<Pedido> colaPedido) {
        this.nombre = nombre;
        this.colaPedido = colaPedido;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Pedido pedido = colaPedido.take();

                if (pedido.getEstado().equals("PROCESANDO")) {

                    System.out.println("   " + nombre + " ENVÍA: " + pedido.getProducto());
                    Thread.sleep(2000 + random.nextInt(3000));

                    pedido.setEstado("ENVIADO");
                    System.out.println("   " + nombre + " COMPLETA ENVÍO: " + pedido.getProducto() + " -> Estado Final: " + pedido.getEstado());

                } else {
                    // si no está procesado, se devuelve a la cola
                    colaPedido.put(pedido);
                    Thread.sleep(100);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
