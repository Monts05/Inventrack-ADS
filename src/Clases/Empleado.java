package inventrack_p1.Clases;

public class Empleado extends Usuario {

    public Empleado(int id, String nombre, String email, String contrasena) {
        super(id, nombre, email, contrasena);
    }

    @Override
    public String getRol() { return "Empleado (Cajero)"; }

    // Hereda consultarInventario, verHistorialMovimientos,
    // registrarVenta y registrarEntrada de Usuario
}
