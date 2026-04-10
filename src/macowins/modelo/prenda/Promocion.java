package macowins.modelo.prenda;

public class Promocion extends EstadoPrenda {

    private double descuento;

    public Promocion(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase - descuento;
    }
}