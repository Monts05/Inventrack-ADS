package inventrack_p1.DAO;

import inventrack_p1.Clases.*;
import inventrack_p1.Bases.ConexionDB;

import java.sql.*;
import java.util.*;

public class UsuarioDAO {

    private Connection conn = ConexionDB.getConn();

    public Usuario validarLogin(String email, String pass) {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM Usuario WHERE email=? AND contrasena=?")) {

            ps.setString(1, email);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id_usuario");
                String nom = rs.getString("nombre");
                String em = rs.getString("email");
                String pw = rs.getString("contrasena");
                String rol = rs.getString("rol");

                return "Administrador".equals(rol)
                        ? new Administrador(id, nom, em, pw)
                        : new Empleado(id, nom, em, pw);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Usuario> getAll() {
        List<Usuario> list = new ArrayList<>();

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Usuario")) {

            while (rs.next()) {
                int id = rs.getInt("id_usuario");
                String n = rs.getString("nombre");
                String e = rs.getString("email");
                String p = rs.getString("contrasena");
                String r = rs.getString("rol");

                list.add("Administrador".equals(r)
                        ? new Administrador(id,n,e,p)
                        : new Empleado(id,n,e,p));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(String nombre, String email, String pass, String rol) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Usuario(nombre,email,contrasena,rol) VALUES(?,?,?,?)")) {

            ps.setString(1, nombre);
            ps.setString(2, email);
            ps.setString(3, pass);
            ps.setString(4, rol);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}