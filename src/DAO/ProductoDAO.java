package inventrack_p1.DAO;

import inventrack_p1.Clases.*;
import inventrack_p1.Bases.ConexionDB;

import java.sql.*;
import java.util.*;

public class ProductoDAO {

    private Connection conn = ConexionDB.getConn();
    private CateogriaDAO categoriaDAO = new CateogriaDAO();

    public List<Producto> getAll() {
        List<Producto> list = new ArrayList<>();
        Map<Integer, Categoria> cats = new HashMap<>();

        for (Categoria c : categoriaDAO.getAll()) {
            cats.put(c.getId(), c);
        }

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Producto")) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id_producto"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio"),
                        null
                );

                p.setCategoria(cats.get(rs.getInt("id_categoria")));
                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public int insert(String nombre, String desc, double precio, int idCat) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Producto(nombre,descripcion,precio,id_categoria) VALUES(?,?,?,?)")) {

            ps.setString(1, nombre);
            ps.setString(2, desc);
            ps.setDouble(3, precio);
            ps.setInt(4, idCat);

            ps.executeUpdate();

            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT last_insert_rowid()");
            return rs.next() ? rs.getInt(1) : -1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void update(int id, String nombre, String desc, double precio, int idCat) {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE Producto SET nombre=?,descripcion=?,precio=?,id_categoria=? WHERE id_producto=?")) {

            ps.setString(1, nombre);
            ps.setString(2, desc);
            ps.setDouble(3, precio);
            ps.setInt(4, idCat);
            ps.setInt(5, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM Producto WHERE id_producto=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}