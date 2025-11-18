package version1;

public class Pedido {
    private final int id;
    private final String producto;
    private String estado;

    public Pedido(int id, String producto) {
        this.id = id;
        this.producto = producto;
        this.estado = "PENDIENTE";
    }

    public int getId() {
        return id;
    }

    public String getProducto() {
        return producto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "version1.Pedido{" +
                "id=" + id +
                ", producto='" + producto + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
