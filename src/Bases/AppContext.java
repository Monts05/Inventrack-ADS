package inventrack_p1.Bases;

import inventrack_p1.Clases.*;
import java.util.ArrayList;
import java.util.List;

public class AppContext {

    private static AppContext instancia;

    // ── Datos ──────────────────────────────────────────────
    public List<Categoria>        categorias  = new ArrayList<>();
    public List<Producto>         productos   = new ArrayList<>();
    public List<Proveedor>        proveedores = new ArrayList<>();
    public List<Inventario>       inventarios = new ArrayList<>();
    public List<Venta>            ventas      = new ArrayList<>();
    public List<EntradaMercancia> entradas    = new ArrayList<>();
    public List<Movimiento>       movimientos = new ArrayList<>();
    public List<Reporte>          reportes    = new ArrayList<>();
    public List<Usuario>          usuarios    = new ArrayList<>();

    // ── Sesión activa ──────────────────────────────────────
    public Usuario usuarioActual = null;

    // ── Contadores de ID ───────────────────────────────────
    public int contCategorias  = 0;
    public int contProductos   = 0;
    public int contProveedores = 0;
    public int contInventarios = 0;
    public int contVentas      = 0;
    public int contEntradas    = 0;
    public int contMovimientos = 0;
    public int contReportes    = 0;
    public int contUsuarios = 2;

    private AppContext() { cargarDatosPrueba(); }

    public static AppContext get() {
        if (instancia == null) instancia = new AppContext();
        return instancia;
    }

    private void cargarDatosPrueba() {
        // Usuarios
        usuarios.add(new Administrador(1, "Admin Principal", "admin@tienda.mx", "admin123"));
        usuarios.add(new Empleado(2, "Carlos Ruiz",    "carlos@tienda.mx", "cajero456"));

        // Categorias
        Categoria elec = new Categoria(++contCategorias, "Electronica",  "Productos electronicos");
        Categoria ali  = new Categoria(++contCategorias, "Alimentos",    "Productos alimenticios");
        categorias.add(elec);
        categorias.add(ali);

        // Productos
        Producto laptop = new Producto(++contProductos, "Laptop HP",      "15 pulgadas",  12999.99, elec);
        Producto mouse  = new Producto(++contProductos, "Mouse Logitech", "Inalambrico",    499.99, elec);
        Producto cafe   = new Producto(++contProductos, "Cafe Premium",   "Molido 500g",     89.99, ali);
        productos.add(laptop); productos.add(mouse); productos.add(cafe);

        // Proveedor
        Proveedor prov = new Proveedor(++contProveedores, "TechSupply SA",
                "Juan Lopez", "juan@techsupply.mx", "555-1234");
        proveedores.add(prov);

        // Inventario
        inventarios.add(new Inventario(++contInventarios, 50, 10, laptop));
        inventarios.add(new Inventario(++contInventarios, 30,  5, mouse));
        inventarios.add(new Inventario(++contInventarios, 100, 20, cafe));
    }
}
