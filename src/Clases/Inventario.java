package inventrack_p1.Clases;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private int id;
    private int stockActual;
    private int stockMinimo;
    private Producto producto;
    private List<AlertaInventario> alertas = new ArrayList<>();
    private int contadorAlertas = 0;

    public Inventario(int id, int stockActual, int stockMinimo, Producto producto) {
        this.id = id;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.producto = producto;
    }

    public int getId() { return id; }
    public int getStockActual() { return stockActual; }
    public int getStockMinimo() { return stockMinimo; }
    public Producto getProducto() { return producto; }
    public void setStockMinimo(int min) { this.stockMinimo = min; }

    public void aumentarStock(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser positiva.");
        stockActual += cantidad;
        System.out.println("[Inventario] Stock aumentado. Stock actual: " + stockActual);
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser positiva.");
        if (cantidad > stockActual) throw new RuntimeException("Stock insuficiente.");
        stockActual -= cantidad;
        System.out.println("[Inventario] Stock reducido. Stock actual: " + stockActual);
        verificarAlerta();
    }

    public boolean verificarAlerta() {
        if (stockActual <= stockMinimo) {
            String msg = "Stock bajo en producto '" + producto.getNombre() +
                    "'. Stock actual: " + stockActual;
            AlertaInventario alerta = new AlertaInventario(++contadorAlertas, msg);
            alertas.add(alerta);
            alerta.notificar();
            return true;
        }
        return false;
    }

    public List<AlertaInventario> getAlertas() { return alertas; }

    public void mostrarEstado() {
        System.out.println("[Inventario] Producto: " + producto.getNombre() +
                " | Stock: " + stockActual + " | Minimo: " + stockMinimo);
    }
}
