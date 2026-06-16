package inventrack_p1.DAO;

import inventrack_p1.Bases.ConexionDB;

import java.sql.*;

public class VentaDAO {

    private Connection conn = ConexionDB.getConn();

    public int insert(String fecha, double total, int idUsuario) {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Venta(fecha,total,id_usuario) VALUES(?,?,?)")) {

            ps.setString(1, fecha);
            ps.setDouble(2, total);
            ps.setInt(3, idUsuario);

            ps.executeUpdate();

            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT last_insert_rowid()");

            return rs.next() ? rs.getInt(1) : -1;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public int count() {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM Venta")) {

            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}