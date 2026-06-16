/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventrack_p1;
import inventrack_p1.Bases.ConexionDB;
import inventrack_p1.Bases.InicializadorDB;

/**
 *
 * @author Montse
 */
import GUI.Login;
import com.formdev.flatlaf.FlatDarkLaf;

public class Inventrack_P1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ConexionDB.inicializar("database.db");
        InicializadorDB.init(ConexionDB.getConn());
        // 2. Look & feel
        FlatDarkLaf.setup();
        try { javax.swing.UIManager.setLookAndFeel(new FlatDarkLaf()); }
        catch (Exception ex) { System.err.println("LookAndFeel error: " + ex.getMessage()); }

        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }
    
}
