package inventrack_p1.Services;

import inventrack_p1.Bases.ConexionDB;
import inventrack_p1.DAO.*;
import inventrack_p1.Clases.*;

import java.sql.*;
import java.util.List;

public class VentaService {

    private VentaDAO ventaDAO = new VentaDAO();
    private InventarioDAO inventarioDAO = new InventarioDAO();
    private MovimientoDAO movimientoDAO = new MovimientoDAO();
    private AlertaDAO alertaDAO = new AlertaDAO();

    public void registrarVenta(List<DetalleVenta> carrito, int idUsuario) throws SQLException {

        double total = carrito.stream()
                .mapToDouble(DetalleVenta::calcularSubtotal)
                .sum();

        String fecha = new Fecha().fechaActual();

        try {

            int idVenta = ventaDAO.insert(fecha, total, idUsuario);

            for (DetalleVenta d : carrito) {

    int idProd = d.getProducto().getId();
    int cant = d.getCantidad();

    System.out.println("Cantidad: " + cant);

    PreparedStatement ps = ConexionDB.getConn().prepareStatement(
            "INSERT INTO DetalleVenta(cantidad,precio_unitario,id_venta,id_producto) VALUES(?,?,?,?)"
    );

    ps.setInt(1, cant);
    ps.setDouble(2, d.getPrecioUnitario());
    ps.setInt(3, idVenta);
    ps.setInt(4, idProd);

    ps.executeUpdate();

    // stock
    ConexionDB.getConn().createStatement().executeUpdate(
            "UPDATE Inventario SET stock_actual = stock_actual - " + cant +
                    " WHERE id_producto = " + idProd
    );

    // movimiento
    movimientoDAO.insert("SALIDA", cant, "Venta ID " + idVenta, idProd);

    // alerta
    verificarAlerta(idProd);
}

        } catch (SQLException e) {
            throw e;
        }
    }

    private void verificarAlerta(int idProducto) {
        try {
            var conn = ConexionDB.getConn();

            var rs = conn.createStatement().executeQuery(
                    "SELECT i.id_inventario, i.stock_actual, i.stock_minimo, p.nombre " +
                            "FROM Inventario i JOIN Producto p ON i.id_producto=p.id_producto " +
                            "WHERE i.id_producto=" + idProducto
            );

            if (rs.next()) {
                int actual = rs.getInt("stock_actual");
                int minimo = rs.getInt("stock_minimo");

                if (actual <= minimo) {
                    alertaDAO.insert(
                            "Stock bajo en " + rs.getString("nombre"),
                            rs.getInt("id_inventario")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}