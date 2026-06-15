package inventrack_p1.Clases;

public class DetalleVenta {
    private int id;
    private int cantidad;
    private double precioUnitario;
    private Producto producto;

    public DetalleVenta(int id, int cantidad, double precioUnitario, Producto producto) {
        this.id = id;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.producto = producto;
    }

    public int getId() { return id; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public void setCantidad(int c) { this.cantidad = c; }
    public Producto getProducto() { return producto; }

    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }
}
