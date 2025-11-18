package version2;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

public class ProductosExclusivos {

    private final ReentrantLock[] locks = new ReentrantLock[6];
    private final String[] nombres = {"A","B","C","D","E","F"};

    public ProductosExclusivos() {
        for (int i = 0; i < locks.length; i++) {
            locks[i] = new ReentrantLock(true);
        }
    }

    public boolean intentarCompra(int producto1, int producto2) throws InterruptedException {

        int a = Math.min(producto1, producto2);
        int b = Math.max(producto1, producto2);

        ReentrantLock lock1 = locks[a];
        ReentrantLock lock2 = locks[b];

        lock1.lock();
        try {
            if (lock2.tryLock(2, TimeUnit.SECONDS)) {
                try {
                    return true;
                } finally {
                    lock2.unlock();
                }
            }
            return false;
        } finally {
            lock1.unlock();
        }
    }
}
