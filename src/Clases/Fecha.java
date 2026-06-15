package inventrack_p1.Clases;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Fecha {
    public static String fechaActual() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.now().format(fmt);
    }
}
