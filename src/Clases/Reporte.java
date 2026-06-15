package inventrack_p1.Clases;

import java.util.List;

public class Reporte {
    private int id;
    private String tipo;
    private String fechaGeneracion;
    private String contenido;

    public Reporte(int id, String tipo) {
        this.id = id;
        this.tipo = tipo;
        this.fechaGeneracion = Fecha.fechaActual();
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getFechaGeneracion() { return fechaGeneracion; }

    public void generar(List<Movimiento> movimientos, List<Inventario> inventarios) {
        contenido = "";
        System.out.println("\n====== REPORTE: " + tipo + " | " + fechaGeneracion + " ======");

        System.out.println("\n-- HISTORIAL DE MOVIMIENTOS --");
        for (Movimiento m : movimientos) {
            System.out.println("  [" + m.getTipo() + "] " + m.getFecha() +
                    " | Producto: " + m.getProducto().getNombre() +
                    " | Cantidad: " + m.getCantidad());
        }

        System.out.println("\n-- INVENTARIO ACTUAL --");
        for (Inventario inv : inventarios) {
            System.out.println("  Producto: " + inv.getProducto().getNombre() +
                    " | Stock: " + inv.getStockActual() +
                    " | Minimo: " + inv.getStockMinimo());
        }
        System.out.println("======================================");
    }

    public void exportar() {
        System.out.println("[Reporte] Exportando reporte ID: " + id);
    }
}
