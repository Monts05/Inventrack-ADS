package inventrack_p1.DAO;

import inventrack_p1.Clases.*;
import inventrack_p1.Bases.ConexionDB;

import java.sql.*;
import java.util.*;

public class InventarioDAO {

    private Connection conn = ConexionDB.getConn();
    private ProductoDAO productoDAO = new ProductoDAO();

    public List<Inventario> getAll() {
        List<Inventario> list = new ArrayList<>();
        Map<Integer, Producto> prods = new HashMap<>();

        for (Producto p : productoDAO.getAll()) {
            prods.put(p.getId(), p);
        }

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Inventario")) {

            while (rs.next()) {
                list.add(new Inventario(
                        rs.getInt("id_inventario"),
                        rs.getInt("stock_actual"),
                        rs.getInt("stock_minimo"),
                        prods.get(rs.getInt("id_producto"))
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(int idProducto, int actual, int minimo) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT OR IGNORE INTO Inventario(stock_actual,stock_minimo,id_producto) VALUES(?,?,?)")) {

            ps.setInt(1, actual);
            ps.setInt(2, minimo);
            ps.setInt(3, idProducto);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMin(int idInventario, int min) {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE Inventario SET stock_minimo=? WHERE id_inventario=?")) {

            ps.setInt(1, min);
            ps.setInt(2, idInventario);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getStock(int idProducto) {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT stock_actual FROM Inventario WHERE id_producto=?")) {

            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    public void sumarStock(int idProducto, int cantidad) {
    try (Statement st = conn.createStatement()) {
        st.executeUpdate(
            "UPDATE Inventario SET stock_actual = stock_actual + " + cantidad +
            " WHERE id_producto = " + idProducto
        );
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}