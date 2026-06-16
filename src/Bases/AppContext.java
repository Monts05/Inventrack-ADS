package inventrack_p1.Bases;

import inventrack_p1.Clases.Usuario;

public class AppContext {

    private static AppContext instancia;

    /** Usuario actualmente en sesión (null si no hay sesión activa). */
    public Usuario usuarioActual = null;

    private AppContext() {}

    public static AppContext get() {
        if (instancia == null) instancia = new AppContext();
        return instancia;
    }
}