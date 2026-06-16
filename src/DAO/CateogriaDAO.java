package inventrack_p1.DAO;

import inventrack_p1.Clases.Categoria;
import inventrack_p1.Bases.ConexionDB;

import java.sql.*;
import java.util.*;

public class CateogriaDAO {

    private Connection conn = ConexionDB.getConn();

    public List<Categoria> getAll() {
        List<Categoria> list = new ArrayList<>();

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Categoria")) {

            while (rs.next()) {
                list.add(new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(String nombre, String desc) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Categoria(nombre,descripcion) VALUES(?,?)")) {

            ps.setString(1, nombre);
            ps.setString(2, desc);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(int id, String nombre, String desc) {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE Categoria SET nombre=?,descripcion=? WHERE id_categoria=?")) {

            ps.setString(1, nombre);
            ps.setString(2, desc);
            ps.setInt(3, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM Categoria WHERE id_categoria=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}