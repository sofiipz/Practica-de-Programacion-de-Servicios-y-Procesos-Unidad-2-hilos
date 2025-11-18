package version2;

import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Cliente implements Runnable {

    private final BlockingQueue<Pedido> colaPedido;
    private static final AtomicInteger contadorPedidos = new AtomicInteger(0);
    private final Random random = new Random();

    private final ProductosExclusivos productos;
    private static final String[] PRODUCTOS = {"A", "B", "C", "D", "E", "F"};

    public Cliente(String nombre, BlockingQueue<Pedido> colaPedido, ProductosExclusivos productos) {
        this.nombre = nombre;
        this.colaPedido = colaPedido;
        this.productos = productos;
    }

    private final String nombre;

    @Override
    public void run() {
        while (true) {
            try {
                if (random.nextDouble() < 0.6) {
                    Pedido pedido = crearPedido();
                    colaPedido.put(pedido);
                    System.out.println(nombre + " genera pedido: " + pedido.getProducto());

                } else {
                    comprarExclusivos();
                }

                Thread.sleep(500 + random.nextInt(1000));

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private Pedido crearPedido() {
        int id = contadorPedidos.incrementAndGet();
        return new Pedido(id, "Producto Amadzon Nº" + id);
    }

    private void comprarExclusivos() {
        int producto1 = random.nextInt(PRODUCTOS.length);
        int producto2;

        do {
            producto2 = random.nextInt(PRODUCTOS.length);
        } while (producto1 == producto2);

        System.out.println(nombre + " intenta exclusivos: " + PRODUCTOS[producto1] + " + " + PRODUCTOS[producto2]);

        try {
            boolean exito = productos.intentarCompra(producto1, producto2);

            if (exito) {
                int id = contadorPedidos.incrementAndGet();
                Pedido pedido = new Pedido(id, "Exclusivo [" + PRODUCTOS[producto1] + " + " + PRODUCTOS[producto2] + "]");
                colaPedido.put(pedido);

                System.out.println(nombre + " compra EXCLUSIVOS " + pedido.getProducto());

            } else {
                System.out.println(nombre + " no consigue exclusivos (ocupados)");
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
