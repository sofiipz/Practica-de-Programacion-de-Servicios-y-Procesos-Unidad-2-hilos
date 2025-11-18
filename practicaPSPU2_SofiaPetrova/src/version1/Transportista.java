package version1;

import java.util.Random;

public class Transportista implements  Runnable{
    private final ColaPedido colaPedido;
    private final String nombre;
    private Random random = new Random();

    public Transportista(String nombre, ColaPedido colaPedido) {
        this.nombre = nombre;
        this.colaPedido = colaPedido;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Pedido pedido = colaPedido.retirar();

                if (pedido.getEstado().equals("PROCESANDO")) {

                    System.out.println("   " + nombre + " ENVÍA: " + pedido.getProducto());

                    Thread.sleep(2000 + random.nextInt(3000));

                    pedido.setEstado("ENVIADO");
                    System.out.println("   " + nombre + " COMPLETA ENVÍO: " + pedido.getProducto() + ". Estado Final: " + pedido.getEstado());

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
