package inventrack_p1.Clases;

public class Proveedor {
    private int id;
    private String Empresa;
    private String Nombre;
    private String email;
    private String telefono;

    public Proveedor(int id, String Empresa, String Nombre, String email, String telefono) {
        this.id = id;
        this.Empresa = Empresa;
        this.Nombre = Nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public int getId() { return id; }
    public String getEmpresa() { return Empresa; }
    public String getEmail() { return email; }
    public String getNombre() { return Nombre; }
    public String getTelefono() { return telefono; }
    public void setEmpresa(String c) { this.Empresa = c; }
    public void setEmail(String e) { email = e; }
    public void setTelefono(String t) { telefono = t; }
    public void setNombre(String c) { this.Nombre = c; }
}
