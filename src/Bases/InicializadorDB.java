package inventrack_p1.Bases;

import java.sql.*;

public class InicializadorDB {

    public static void init(Connection conn) {
        try {
            crearTablas(conn);
            insertarDatosInicialesSiVacio(conn);
        } catch (SQLException e) {
            throw new RuntimeException("Error inicializando DB", e);
        }
    }

    private static void crearTablas(Connection conn) throws SQLException {
        try (Statement s = conn.createStatement()) {

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Usuario (
                  id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
                  nombre TEXT NOT NULL,
                  email TEXT NOT NULL UNIQUE,
                  contrasena TEXT NOT NULL,
                  rol TEXT NOT NULL
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Categoria (
                  id_categoria INTEGER PRIMARY KEY AUTOINCREMENT,
                  nombre TEXT NOT NULL,
                  descripcion TEXT
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Producto (
                  id_producto INTEGER PRIMARY KEY AUTOINCREMENT,
                  nombre TEXT NOT NULL,
                  descripcion TEXT,
                  precio REAL NOT NULL,
                  id_categoria INTEGER NOT NULL,
                  FOREIGN KEY(id_categoria) REFERENCES Categoria(id_categoria)
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Inventario (
                  id_inventario INTEGER PRIMARY KEY AUTOINCREMENT,
                  stock_actual INTEGER NOT NULL DEFAULT 0,
                  stock_minimo INTEGER NOT NULL DEFAULT 0,
                  id_producto INTEGER NOT NULL UNIQUE,
                  FOREIGN KEY(id_producto) REFERENCES Producto(id_producto)
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Proveedor (
                  id_proveedor INTEGER PRIMARY KEY AUTOINCREMENT,
                  nombre TEXT NOT NULL,
                  contacto TEXT,
                  email TEXT,
                  telefono TEXT
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Venta (
                  id_venta INTEGER PRIMARY KEY AUTOINCREMENT,
                  fecha TEXT NOT NULL,
                  total REAL NOT NULL,
                  id_usuario INTEGER NOT NULL,
                  FOREIGN KEY(id_usuario) REFERENCES Usuario(id_usuario)
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS DetalleVenta (
                  id_detalle_venta INTEGER PRIMARY KEY AUTOINCREMENT,
                  cantidad INTEGER NOT NULL,
                  precio_unitario REAL NOT NULL,
                  id_venta INTEGER NOT NULL,
                  id_producto INTEGER NOT NULL,
                  FOREIGN KEY(id_venta) REFERENCES Venta(id_venta),
                  FOREIGN KEY(id_producto) REFERENCES Producto(id_producto)
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS EntradaMercancia (
                  id_entrada INTEGER PRIMARY KEY AUTOINCREMENT,
                  fecha TEXT NOT NULL,
                  costo_total REAL NOT NULL,
                  id_proveedor INTEGER NOT NULL,
                  id_usuario INTEGER NOT NULL,
                  FOREIGN KEY(id_proveedor) REFERENCES Proveedor(id_proveedor),
                  FOREIGN KEY(id_usuario) REFERENCES Usuario(id_usuario)
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS DetalleEntrada (
                  id_detalle_entrada INTEGER PRIMARY KEY AUTOINCREMENT,
                  cantidad INTEGER NOT NULL,
                  costo_unitario REAL NOT NULL,
                  id_entrada INTEGER NOT NULL,
                  id_producto INTEGER NOT NULL,
                  FOREIGN KEY(id_entrada) REFERENCES EntradaMercancia(id_entrada),
                  FOREIGN KEY(id_producto) REFERENCES Producto(id_producto)
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS Movimiento (
                  id_movimiento INTEGER PRIMARY KEY AUTOINCREMENT,
                  tipo TEXT NOT NULL,
                  fecha TEXT NOT NULL,
                  cantidad INTEGER NOT NULL,
                  descripcion TEXT,
                  id_producto INTEGER NOT NULL,
                  FOREIGN KEY(id_producto) REFERENCES Producto(id_producto)
                )
            """);

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS AlertaInventario (
                  id_alerta INTEGER PRIMARY KEY AUTOINCREMENT,
                  estado INTEGER NOT NULL DEFAULT 1,
                  fecha_creacion TEXT NOT NULL,
                  mensaje TEXT NOT NULL,
                  id_inventario INTEGER NOT NULL,
                  FOREIGN KEY(id_inventario) REFERENCES Inventario(id_inventario)
                )
            """);
        }
    }

    private static void insertarDatosInicialesSiVacio(Connection conn) throws SQLException {

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM Usuario")) {

            if (rs.next() && rs.getInt(1) == 0) {
                seed(conn);
            }
        }
    }

    private static void seed(Connection conn) throws SQLException {

        try (Statement s = conn.createStatement()) {

            // Usuarios
            s.executeUpdate("INSERT INTO Usuario(nombre,email,contrasena,rol) VALUES('Admin Principal','admin@tienda.mx','admin123','Administrador')");
            s.executeUpdate("INSERT INTO Usuario(nombre,email,contrasena,rol) VALUES('Carlos Ruiz','carlos@tienda.mx','cajero456','Empleado')");

            // Categorias
            s.executeUpdate("INSERT INTO Categoria(nombre,descripcion) VALUES('Electronica','Productos electronicos')");
            s.executeUpdate("INSERT INTO Categoria(nombre,descripcion) VALUES('Alimentos','Productos alimenticios')");

            // Productos
            s.executeUpdate("INSERT INTO Producto(nombre,descripcion,precio,id_categoria) VALUES('Laptop HP','15 pulgadas',12999.99,1)");
            s.executeUpdate("INSERT INTO Producto(nombre,descripcion,precio,id_categoria) VALUES('Mouse Logitech','Inalambrico',499.99,1)");
            s.executeUpdate("INSERT INTO Producto(nombre,descripcion,precio,id_categoria) VALUES('Cafe Premium','Molido 500g',89.99,2)");

            // Inventario
            s.executeUpdate("INSERT INTO Inventario(stock_actual,stock_minimo,id_producto) VALUES(50,10,1)");
            s.executeUpdate("INSERT INTO Inventario(stock_actual,stock_minimo,id_producto) VALUES(30,5,2)");
            s.executeUpdate("INSERT INTO Inventario(stock_actual,stock_minimo,id_producto) VALUES(100,20,3)");

            // Proveedor
            s.executeUpdate("INSERT INTO Proveedor(nombre,contacto,email,telefono) VALUES('TechSupply SA','Juan Lopez','juan@techsupply.mx','555-1234')");
        }
    }
}