package version1;

public class Main {
    public static void main(String[] args) {

        ColaPedido colaPedidos = new ColaPedido();
        ProductosExclusivos productosExclusivos = new ProductosExclusivos();

        // hilos clientes
        Cliente cliente1 = new Cliente("Cliente1", colaPedidos, productosExclusivos);
        Cliente cliente2 = new Cliente("Cliente2", colaPedidos, productosExclusivos);
        Cliente cliente3 = new Cliente("Cliente3", colaPedidos, productosExclusivos);

        // hilo version1.GestorAlmacen
        GestorAlmacen gestor1 = new GestorAlmacen("Gestor1", colaPedidos);
        Thread hiloGestor1 = new Thread(gestor1);

        // hilo transportista
        Transportista transportista1 = new Transportista("Transportista1", colaPedidos);

        Thread hiloTransportista1 = new Thread(transportista1);

        System.out.println("--- S I M U L A C I Ó N  A M A D Z O N  V1: ---");

        cliente1.start();
        cliente2.start();
        cliente3.start();
        hiloGestor1.start();
        hiloTransportista1.start();
    }
}