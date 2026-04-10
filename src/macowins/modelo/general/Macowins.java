package macowins.modelo.general;

import macowins.modelo.venta.Venta;
import java.util.ArrayList;
import java.util.List;

public class Macowins {

    private List<Venta> ventas = new ArrayList<>();

    public void registrarVenta(Venta venta) {
        ventas.add(venta);
    }

    public double gananciasDelDia(String fecha) {

        double totalGanancia = 0;

        for (Venta venta : ventas) {
            if (venta.getFecha().equals(fecha)) {
                totalGanancia += venta.total();
            }
        }

        return totalGanancia;
    }
}