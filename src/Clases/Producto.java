package inventrack_p1.Clases;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private Categoria categoria;

    public Producto(int id, String nombre, String descripcion, double precio, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
        if (categoria != null)
            categoria.agregarProducto(this);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public Categoria getCategoria() { return categoria; }

    public void setNombre(String n) { nombre = n; }
    public void setDescripcion(String d) { descripcion = d; }
    public void setCategoria(Categoria c) { categoria = c; }
    @Override public String toString() { return nombre; }
    public void setPrecio(double p) {
        if (p < 0) throw new IllegalArgumentException("El precio no puede ser negativo.");
        this.precio = p;
    }

    public void agregar()  { System.out.println("[Producto] Agregado: " + nombre); }
    public void editar()   { System.out.println("[Producto] Editado: " + nombre); }
    public void eliminar() { System.out.println("[Producto] Eliminado: " + nombre); }

    public Producto consultar() {
        System.out.printf("[Producto] ID: %d | Nombre: %s | Precio: $%.2f%n", id, nombre, precio);
        return this;
    }
}
