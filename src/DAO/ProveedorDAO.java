package inventrack_p1.DAO;

import inventrack_p1.Clases.Proveedor;
import inventrack_p1.Bases.ConexionDB;

import java.sql.*;
import java.util.*;

public class ProveedorDAO {

    private Connection conn = ConexionDB.getConn();

    public List<Proveedor> getAll() {

        List<Proveedor> list = new ArrayList<>();

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Proveedor ORDER BY id_proveedor")) {

            while (rs.next()) {

                list.add(new Proveedor(
                        rs.getInt("id_proveedor"),
                        rs.getString("nombre"),
                        rs.getString("contacto"),
                        rs.getString("email"),
                        rs.getString("telefono")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(String empresa, String contacto, String email, String telefono) {

        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Proveedor(nombre,contacto,email,telefono) VALUES(?,?,?,?)")) {

            ps.setString(1, empresa);
            ps.setString(2, contacto);
            ps.setString(3, email);
            ps.setString(4, telefono);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(int id, String empresa, String contacto, String email, String telefono) {

        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE Proveedor SET nombre=?,contacto=?,email=?,telefono=? WHERE id_proveedor=?")) {

            ps.setString(1, empresa);
            ps.setString(2, contacto);
            ps.setString(3, email);
            ps.setString(4, telefono);
            ps.setInt(5, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {

        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM Proveedor WHERE id_proveedor=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}