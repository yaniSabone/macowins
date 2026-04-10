package macowins.modelo.venta;

import macowins.modelo.prenda.Prenda;

public class ItemVenta {

    private Prenda prenda;
    private int cantidad;

    public ItemVenta(Prenda prenda, int cantidad) {
        this.prenda = prenda;
        this.cantidad = cantidad;
    }

    public Prenda getPrenda() {
        return prenda;
    }

    public int getCantidad() {
        return cantidad;
    }
}