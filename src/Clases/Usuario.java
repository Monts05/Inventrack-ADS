package inventrack_p1.Clases;

import java.util.List;

public abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String email;
    protected String contrasena;

    public Usuario(int id, String nombre, String email, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getContra() { return contrasena; }

    public boolean iniciarSesion(String emailIngresado, String pass) {
        if (emailIngresado.equals(email) && pass.equals(contrasena)) {
            System.out.println("[Sesion] Bienvenido, " + nombre + "!");
            return true;
        }
        System.out.println("[Sesion] Credenciales invalidas.");
        return false;
    }

    public void cerrarSesion() {
        System.out.println("[Sesion] Sesion cerrada. Hasta luego, " + nombre + "!");
    }

    public void consultarInventario(List<Inventario> inventarios) {
        System.out.println("\n[Inventario] Consulta de stock:");
        for (Inventario inv : inventarios) inv.mostrarEstado();
    }

    public void verHistorialMovimientos(List<Movimiento> movimientos) {
        System.out.println("\n[Historial] Movimientos registrados:");
        for (Movimiento m : movimientos) m.registrar();
    }

    public Venta registrarVenta(int id) {
        System.out.println("[Usuario:" + nombre + "] Iniciando registro de venta...");
        return new Venta(id);
    }

    public EntradaMercancia registrarEntrada(int id, Proveedor proveedor) {
        System.out.println("[Usuario:" + nombre + "] Iniciando registro de entrada...");
        return new EntradaMercancia(id, proveedor);
    }

    // Método abstracto para identificar el rol (equivalente al virtual puro en C++)
    public abstract String getRol();
}
