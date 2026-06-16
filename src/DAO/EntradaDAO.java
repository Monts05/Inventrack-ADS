package inventrack_p1.DAO;

import inventrack_p1.Bases.ConexionDB;

import java.sql.*;

public class EntradaDAO {

    private Connection conn = ConexionDB.getConn();

    public int insert(String fecha, double costo, int idProveedor, int idUsuario) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO EntradaMercancia(fecha,costo_total,id_proveedor,id_usuario) VALUES(?,?,?,?)")) {

            ps.setString(1, fecha);
            ps.setDouble(2, costo);
            ps.setInt(3, idProveedor);
            ps.setInt(4, idUsuario);

            ps.executeUpdate();

            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT last_insert_rowid()");

            return rs.next() ? rs.getInt(1) : -1;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
}