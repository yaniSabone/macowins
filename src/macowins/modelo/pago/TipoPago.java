package macowins.modelo.pago;

import macowins.modelo.venta.ItemVenta;
import java.util.List;

public abstract class TipoPago {
    public abstract double calcularRecargo(double total, List<ItemVenta> items);
}