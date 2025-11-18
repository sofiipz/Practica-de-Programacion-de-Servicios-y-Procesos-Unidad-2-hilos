package version2;

import version2.*;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class Main {
    public static void main(String[] args) {

        BlockingQueue<Pedido> colaPedidos = new LinkedBlockingQueue<>(25);
        ProductosExclusivos productos = new ProductosExclusivos();

        ExecutorService poolClientes = Executors.newFixedThreadPool(3);
        ExecutorService poolGestores = Executors.newFixedThreadPool(1);
        ExecutorService poolTransportistas = Executors.newFixedThreadPool(1);


        poolClientes.submit(new Cliente("Cliente1", colaPedidos, productos));
        poolClientes.submit(new Cliente("Cliente2", colaPedidos, productos));
        poolClientes.submit(new Cliente("Cliente3", colaPedidos, productos));

        poolGestores.submit(new GestorAlmacen("Gestor1", colaPedidos));

        poolTransportistas.submit(new Transportista("Transportista1", colaPedidos));

        System.out.println("--- S I M U L A C I Ó N  A M A D Z O N  V2 ---");
    }
}
