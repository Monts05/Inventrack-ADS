package inventrack_p1.Services;

import inventrack_p1.DAO.*;
import inventrack_p1.Clases.*;

import java.util.List;

public class EntradaServices {

    private EntradaDAO entradaDAO = new EntradaDAO();
    private MovimientoDAO movimientoDAO = new MovimientoDAO();
    private InventarioDAO inventarioDAO = new InventarioDAO();

    public void registrarEntrada(List<DetalleEntrada> items, int idProveedor, int idUsuario) {

        double costo = items.stream()
                .mapToDouble(DetalleEntrada::calcularSubtotal)
                .sum();

        String fecha = new Fecha().fechaActual();

        int idEntrada = entradaDAO.insert(fecha, costo, idProveedor, idUsuario);

        for (DetalleEntrada d : items) {

            int idProd = d.getProducto().getId();
            int cant = d.getCantidad();

            inventarioDAO.sumarStock(idProd, cant);

            movimientoDAO.insert("ENTRADA", cant, "Entrada ID " + idEntrada, idProd);
        }
    }
}