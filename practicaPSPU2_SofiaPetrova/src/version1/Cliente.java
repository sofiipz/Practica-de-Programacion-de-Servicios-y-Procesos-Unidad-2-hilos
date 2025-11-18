package version1;

import java.util.Random;

public class Cliente extends Thread{

    private final ColaPedido colaPedido;
    private static int contadorPedidos = 0;
    private Random random = new Random();

    private final ProductosExclusivos productos;
    private static final String[] PRODUCTOS = {"A", "B", "C", "D", "E", "F"};


    public Cliente(String nombre, ColaPedido colaPedido, ProductosExclusivos productos) {
        super(nombre);
        this.colaPedido = colaPedido;
        this.productos = productos;
    }

    @Override
    public void run() {
        while (true) {
            try {

                //60% pedidos normales, 40% productos exclusivos
                if (random.nextDouble() < 0.6) {
                    Pedido pedido = crearPedido();
                    colaPedido.añadir(pedido);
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
        int id;

        synchronized (Cliente.class) {
            id = ++contadorPedidos;
        }

        String productoGenerico = "Producto Amadzon Nº" + id;
        return new Pedido(id, productoGenerico);
    }

    private void comprarExclusivos() {
        int producto1 = random.nextInt(PRODUCTOS.length);
        int producto2;

        do {
            producto2 = random.nextInt(PRODUCTOS.length);
        } while (producto1 == producto2);

        System.out.println(getName() + " empieza la compra exclusiva [" + PRODUCTOS[producto1] + ", " + PRODUCTOS[producto2] + "]");

        boolean exito = false;

        try {
            productos.asegurarPrimero(producto1);
            System.out.println(getName() + " reserva " + PRODUCTOS[producto1]);

            Thread.sleep(100 + random.nextInt(500));

            boolean segundo = productos.intentarAsegurarSegundo(producto2);

            if (segundo) {
                System.out.println(getName() + " reserva " + PRODUCTOS[producto2]);
                productos.confirmarCompra(producto1, producto2);
                exito = true;
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if (!exito) {
                productos.liberar(producto1, producto2);
                System.out.println(getName() + " libera los dos productos");
            }
        }
        }

}
