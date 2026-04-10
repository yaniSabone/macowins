package macowins.modelo.pago;

import macowins.modelo.venta.ItemVenta;
import java.util.List;

public class Efectivo extends TipoPago {
    @Override
    public double calcularRecargo(double total, List<ItemVenta> items) {
        return total;
    }
}