package macowins.modelo.venta;

import macowins.modelo.pago.TipoPago;
import java.util.List;

public class Venta {

    private List<ItemVenta> items;
    private String fecha;
    private TipoPago tipoPago;

    public Venta(List<ItemVenta> items, String fecha, TipoPago tipoPago) {
        this.items = items;
        this.fecha = fecha;
        this.tipoPago = tipoPago;
    }

    public String getFecha() {
        return fecha;
    }

    public double total() {
        double total = 0;

        for (ItemVenta item : items) {
            total += item.getPrenda().precio() * item.getCantidad();
        }

        return tipoPago.calcularRecargo(total, items);
    }
}