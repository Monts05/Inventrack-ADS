package inventrack_p1.DAO;

import inventrack_p1.Bases.ConexionDB;
import inventrack_p1.Clases.Fecha;

import java.sql.*;
import java.util.*;

public class AlertaDAO {

    private Connection conn = ConexionDB.getConn();

    public void insert(String mensaje, int idInventario) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO AlertaInventario(estado,fecha_creacion,mensaje,id_inventario) VALUES(1,?,?,?)")) {

            ps.setString(1, new Fecha().fechaActual());
            ps.setString(2, mensaje);
            ps.setInt(3, idInventario);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Object[]> getTableData() {
        List<Object[]> list = new ArrayList<>();

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT p.nombre, a.mensaje, a.fecha_creacion, a.estado " +
                             "FROM AlertaInventario a " +
                             "JOIN Inventario i ON a.id_inventario = i.id_inventario " +
                             "JOIN Producto p ON i.id_producto = p.id_producto")) {

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4) == 1 ? "Activa" : "Inactiva"
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}