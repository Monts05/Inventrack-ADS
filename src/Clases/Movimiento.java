package inventrack_p1.Clases;

public class Movimiento {
    private int id;
    private String tipo;
    private String fecha;
    private int cantidad;
    private String descripcion;
    private Producto producto;

    public Movimiento(int id, String tipo, int cantidad, String descripcion, Producto producto) {
        this.id = id;
        this.tipo = tipo;
        this.fecha = Fecha.fechaActual();
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.producto = producto;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getFecha() { return fecha; }
    public int getCantidad() { return cantidad; }
    public Producto getProducto() { return producto; }

    public void registrar() {
        System.out.println("[Movimiento] ID: " + id +
                " | Tipo: " + tipo +
                " | Producto: " + producto.getNombre() +
                " | Cantidad: " + cantidad +
                " | Fecha: " + fecha);
    }
}
