/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventrack_p1;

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
        FlatDarkLaf.setup();
        try {
               javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatDarkLaf());
        } 
        catch (Exception ex) {
            System.err.println("Error al inicializar");
        }
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }
    
}
