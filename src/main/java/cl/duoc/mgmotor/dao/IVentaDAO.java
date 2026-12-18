package cl.duoc.mgmotor.dao;

import cl.duoc.mgmotor.model.VentaMG;
import java.util.List;

public interface IVentaDAO {
    /**
     * Registra la venta de forma transaccional: inserta el cliente (si no existe),
     * inserta la venta y actualiza el estado del vehículo. Todo o nada.
     */
    boolean registrarVenta(VentaMG venta);
    List<VentaMG> listarTodas();
}
