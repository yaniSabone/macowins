package macowins.modelo.pago;

import macowins.modelo.venta.ItemVenta;
import java.util.List;

public class Tarjeta extends TipoPago {

    private int cuotas;
    private double coeficiente;

    public Tarjeta(int cuotas, double coeficiente) {
        this.cuotas = cuotas;
        this.coeficiente = coeficiente;
    }

    @Override
    public double calcularRecargo(double total, List<ItemVenta> items) {

        double recargo = cuotas * coeficiente;

        for (ItemVenta item : items) {
            recargo += item.getPrenda().precio() * 0.01 * item.getCantidad();
        }

        return total + recargo;
    }
}