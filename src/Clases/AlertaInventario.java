package inventrack_p1.Clases;

public class AlertaInventario {
    private int id;
    private boolean estado; // true = activa
    private String fechaCreacion;
    private String mensaje;

    public AlertaInventario(int id, String mensaje) {
        this.id = id;
        this.estado = true;
        this.fechaCreacion = Fecha.fechaActual();
        this.mensaje = mensaje;
    }

    public int getId() { return id; }
    public boolean isActiva() { return estado; }
    public String getFechaCreacion() { return fechaCreacion; }

    public String getMensaje() { return mensaje; }
    public void configurar(boolean nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("[Alerta] ID " + id + " configurada. Estado: " + (estado ? "Activa" : "Inactiva"));
    }

    public void notificar() {
        if (estado)
            System.out.println("[ALERTA] " + fechaCreacion + " - " + mensaje);
    }
}
