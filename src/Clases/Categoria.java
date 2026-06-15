package inventrack_p1.Clases;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private int id;
    private String nombre;
    private String descripcion;
    private List<Producto> productos = new ArrayList<>();

    public Categoria(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public void setNombre(String n) { nombre = n; }
    public void setDescripcion(String d) { descripcion = d; }
    @Override public String toString() { return nombre; }

    public void agregarProducto(Producto p) { productos.add(p); }
    public List<Producto> getProductos() { return productos; }
}
