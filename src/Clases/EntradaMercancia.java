package inventrack_p1.Clases;

import java.util.ArrayList;
import java.util.List;

public class EntradaMercancia {
    private int id;
    private String fecha;
    private double costoTotal;
    private List<DetalleEntrada> detalles = new ArrayList<>();
    private Proveedor proveedor;

    public EntradaMercancia(int id, Proveedor proveedor) {
        this.id = id;
        this.fecha = Fecha.fechaActual();
        this.costoTotal = 0.0;
        this.proveedor = proveedor;
    }

    public int getId() { return id; }
    public String getFecha() { return fecha; }
    public double getCostoTotal() { return costoTotal; }
    public Proveedor getProveedor() { return proveedor; }

    public void agregarDetalle(DetalleEntrada detalle) {
        detalles.add(detalle);
    }

    public double calcularCosto() {
        costoTotal = 0.0;
        for (DetalleEntrada d : detalles) costoTotal += d.calcularSubtotal();
        return costoTotal;
    }

    // Registra la entrada, actualiza inventario y genera movimiento
    public void registrar(List<Inventario> inventarios, List<Movimiento> movimientos, int[] contMovimientos) {
        calcularCosto();
        System.out.println("\n[Entrada] Registrando entrada ID: " + id +
                " | Proveedor: " + proveedor.getNombre() +
                " | Fecha: " + fecha);
        for (DetalleEntrada d : detalles) {
            // Aumentar stock
            for (Inventario inv : inventarios) {
                if (inv.getProducto().getId() == d.getProducto().getId()) {
                    inv.aumentarStock(d.getCantidad());
                    break;
                }
            }
            // Generar movimiento
            Movimiento mov = new Movimiento(++contMovimientos[0], "ENTRADA",
                    d.getCantidad(), "Entrada ID " + id, d.getProducto());
            movimientos.add(mov);
            mov.registrar();
        }
        System.out.printf("[Entrada] Costo total: $%.2f%n", costoTotal);
    }
}
