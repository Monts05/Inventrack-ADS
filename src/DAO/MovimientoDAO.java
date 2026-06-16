package inventrack_p1.DAO;

import inventrack_p1.Clases.Movimiento;
import inventrack_p1.Clases.Producto;
import inventrack_p1.Clases.Fecha;
import inventrack_p1.Bases.ConexionDB;

import java.sql.*;
import java.util.*;

public class MovimientoDAO {

    private Connection conn = ConexionDB.getConn();
    private ProductoDAO productoDAO = new ProductoDAO();

    public void insert(String tipo, int cantidad, String desc, int idProducto) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Movimiento(tipo,fecha,cantidad,descripcion,id_producto) VALUES(?,?,?,?,?)")) {

            ps.setString(1, tipo);
            ps.setString(2, new Fecha().fechaActual());
            ps.setInt(3, cantidad);
            ps.setString(4, desc);
            ps.setInt(5, idProducto);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Movimiento> getAll() {
        List<Movimiento> list = new ArrayList<>();
        Map<Integer, Producto> prods = new HashMap<>();

        for (Producto p : productoDAO.getAll()) {
            prods.put(p.getId(), p);
        }

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Movimiento")) {

            while (rs.next()) {
                list.add(new Movimiento(
                        rs.getInt("id_movimiento"),
                        rs.getString("tipo"),
                        rs.getInt("cantidad"),
                        rs.getString("descripcion"),
                        prods.get(rs.getInt("id_producto"))
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public long countByTipo(String tipo) {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT COUNT(*) FROM Movimiento WHERE tipo=?")) {

            ps.setString(1, tipo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getLong(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}