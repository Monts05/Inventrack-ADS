/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventrack_p1.Bases;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Admin
 */
public class ConexionDB {
    private static Connection conn;

    // ── INICIALIZACIÓN ────────────────────────────────────────────────────────

    public static void inicializar(String rutaDB) {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:" + rutaDB);
        } catch (Exception e) {
            throw new RuntimeException("Error BD: " + e.getMessage(), e);
        }
    }

  public static Connection getConn() { return conn; }

}
