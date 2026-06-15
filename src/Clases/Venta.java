package inventrack_p1.Clases;

import java.util.ArrayList;
import java.util.List;

public class Venta {
    private int id;
    private String fecha;
    private double total;
    private List<DetalleVenta> detalles = new ArrayList<>();

    public Venta(int id) {
        this.id = id;
        this.fecha = Fecha.fechaActual();
        this.total = 0.0;
    }

    public int getId() { return id; }
    public String getFecha() { return fecha; }
    public double getTotal() { return total; }

    public void agregarDetalle(DetalleVenta detalle) {
        detalles.add(detalle);
    }

    public double calcularTotal() {
        total = 0.0;
        for (DetalleVenta d : detalles) total += d.calcularSubtotal();
        return total;
    }

    // Registra la venta, actualiza inventario y genera movimiento
    public void registrar(List<Inventario> inventarios, List<Movimiento> movimientos, int[] contMovimientos) {
        calcularTotal();
        System.out.println("\n[Venta] Registrando venta ID: " + id + " | Fecha: " + fecha);
        for (DetalleVenta d : detalles) {
            // Reducir stock
            for (Inventario inv : inventarios) {
                if (inv.getProducto().getId() == d.getProducto().getId()) {
                    inv.reducirStock(d.getCantidad());
                    break;
                }
            }
            // Generar movimiento
            Movimiento mov = new Movimiento(++contMovimientos[0], "SALIDA",
                    d.getCantidad(), "Venta ID " + id, d.getProducto());
            movimientos.add(mov);
            mov.registrar();
        }
        System.out.printf("[Venta] Total: $%.2f%n", total);
    }
}
