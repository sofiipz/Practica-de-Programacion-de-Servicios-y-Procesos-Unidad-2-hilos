package version1;

import java.util.Random;

public class ProductosExclusivos {

    private final boolean[] ocupado = new boolean[6];
    private final String[] nombres = {"A", "B", "C", "D", "E", "F"};

    private long tiempoEsperaMax = 4000;
    private final Random random = new Random();

    public synchronized void asegurarPrimero(int i) throws InterruptedException {
        while (ocupado[i]) {
            wait();
        }
        ocupado[i] = true;
    }

    public synchronized boolean intentarAsegurarSegundo(int i) throws InterruptedException {
        long inicio = System.currentTimeMillis();

        while (ocupado[i]) {
            long restante = tiempoEsperaMax - (System.currentTimeMillis() - inicio);

            if (restante <= 0) {
                return false;
            }
            wait(restante);
        }

        ocupado[i] = true;
        return true;
    }

    public synchronized void confirmarCompra(int p1, int p2) throws InterruptedException {
        Thread.sleep(tiempoAleatorio());
        Thread.sleep(tiempoAleatorio());
    }

    public synchronized void liberar(int producto1, int produto2) {
        ocupado[producto1] = false;
        ocupado[produto2] = false;
        notifyAll();
    }

    private long tiempoAleatorio() {
        return 2000 + random.nextInt(3001);
    }
}
