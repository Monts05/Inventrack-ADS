package inventrack_p1.Clases;

import java.util.ArrayList;
import java.util.List;

public class Administrador extends Usuario {
    private List<Reporte> reportes = new ArrayList<>();
    private int contadorReportes = 0;

    public Administrador(int id, String nombre, String email, String contrasena) {
        super(id, nombre, email, contrasena);
    }

    @Override
    public String getRol() { return "Administrador"; }

    public void gestionarProductos(Producto p, String accion) {
        switch (accion) {
            case "agregar"  -> p.agregar();
            case "editar"   -> p.editar();
            case "eliminar" -> p.eliminar();
            default -> System.out.println("[Admin] Accion no reconocida.");
        }
    }

    public Reporte consultarReportes(String tipo, List<Movimiento> movimientos, List<Inventario> inventarios) {
        Reporte r = new Reporte(++contadorReportes, tipo);
        r.generar(movimientos, inventarios);
        reportes.add(r);
        return r;
    }

    public void configurarAlertas(Inventario inv, int nuevoStockMinimo) {
        inv.setStockMinimo(nuevoStockMinimo);
        System.out.println("[Admin] Stock minimo actualizado a: " + nuevoStockMinimo +
                " para producto: " + inv.getProducto().getNombre());
        inv.verificarAlerta();
    }
}
