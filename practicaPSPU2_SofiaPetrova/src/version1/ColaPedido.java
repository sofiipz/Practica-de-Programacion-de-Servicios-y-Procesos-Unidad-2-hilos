package version1;

import java.util.LinkedList;
import java.util.Queue;

public class ColaPedido {
    private final int CAPACIDAD_MAXIMA = 25;

    private final Queue<Pedido> colaPedidos;

    public ColaPedido() {
        this.colaPedidos = new LinkedList<>();
    }

    public synchronized void añadir(Pedido p) throws InterruptedException {
        while (colaPedidos.size() == CAPACIDAD_MAXIMA) {
            System.out.println("Almacén lleno. Cliente esperando para añadir: " + p.getProducto());
            wait();
        }

        // se añade el pedido si hay sitio en la cola
        colaPedidos.add(p);
        System.out.println("Cliente produce pedido: " + p);

        notifyAll(); //avisa de que se añade un pedido nuevo por si el almacén está esperando
    }

    public synchronized Pedido retirar() throws InterruptedException {
        while (colaPedidos.isEmpty()) {
            System.out.println("Almacén vacío. Gestor esperando por pedidos...");
            wait();
        }

        //si hay oedidos, se quita uno
        Pedido pedido = colaPedidos.poll(); //el primer elemento de la cola
        System.out.println("Gestor retira pedido: " + pedido.getProducto());

        notifyAll(); //despierta Clientes que esperen
        return pedido;
    }
}
