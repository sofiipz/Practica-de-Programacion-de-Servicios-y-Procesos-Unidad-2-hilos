**Práctica de PSP (Programación de Servicios y Procesos)**

Este proyecto simula la cadena de trabajo de una tienda online llamada **Amadzon**, donde varios hilos interactúan simultáneamente: **Clientes**, **Gestores de almacén** y **Transportistas**.  
Todos ellos trabajan sobre pedidos y productos exclusivos con reglas estrictas para evitar problemas de concurrencia como **interbloqueos (deadlocks)** o **condiciones de carrera**.

---

##  Objetivo General
Simular el ciclo de vida de un pedido en una tienda online:
1. **PENDIENTE**  
2. **PROCESANDO**  
3. **ENVIADO**

Todo ello con recursos limitados:
- Cola de pedidos con capacidad 25  
- Productos exclusivos A-F (solo 1 unidad cada uno)  
- Paquetes de 2 productos  
- Reglas de bloqueo para evitar deadlocks  

---

# Versión 1 – Sincronización Clásica (Monitores)

### Tecnologías utilizadas:
- `synchronized`
- `wait()`, `notifyAll()`
- Arrays booleanos para controlar disponibilidad de productos

### Características:
- La cola de pedidos se implementa manualmente con `Queue`.
- Los hilos esperan cuando la cola está llena o vacía.
- Los productos exclusivos se gestionan con monitorización tradicional:
  - Espera indefinida con `wait()`
  - Intento con timeout para el segundo producto
- Se debe liberar el primer producto si el segundo no se consigue.

### Ventajas:
✔ Simulación completa del mecanismo clásico  
✔ Control total sobre bloqueos  

---

# Versión 2 – Concurrencia Avanzada (`java.util.concurrent`)

### Tecnologías utilizadas:
- `BlockingQueue<Pedido>`
- `ExecutorService`
- `AtomicInteger`
- `ReentrantLock` + `tryLock()`

### Características:
- La cola de pedidos gestiona automáticamente bloqueo y sincronización.
- Los hilos se gestionan con pools (`Executors.newFixedThreadPool`).
- Cada producto tiene su propio `ReentrantLock`.
- Para evitar deadlock, se sigue un **orden global de bloqueo**:
  - Siempre se bloquea primero el producto con menor índice.
- El segundo producto se intenta obtener con timeout:
  - Si falla, se libera el primero inmediatamente.

### Ventajas:
✔ Código más limpio  
✔ Sin riesgo de interbloqueos  
✔ Mejor rendimiento y escalabilidad  
✔ Sin necesidad de `wait()/notifyAll()`  


---

Fecha: noviembre 2025







