package inventrack_p1.Clases;

public class DetalleEntrada {
    private int id;
    private int cantidad;
    private double costoUnitario;
    private Producto producto;

    public DetalleEntrada(int id, int cantidad, double costoUnitario, Producto producto) {
        this.id = id;
        this.cantidad = cantidad;
        this.costoUnitario = costoUnitario;
        this.producto = producto;
    }

    public int getId() { return id; }
    public int getCantidad() { return cantidad; }
    public double getCostoUnitario() { return costoUnitario; }
    public Producto getProducto() { return producto; }

    public double calcularSubtotal() {
        return cantidad * costoUnitario;
    }
}
