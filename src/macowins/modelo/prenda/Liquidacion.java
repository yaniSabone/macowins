package macowins.modelo.prenda;

public class Liquidacion extends EstadoPrenda {
    @Override
    public double calcularPrecio(double precioBase) {
        return precioBase * 0.5;
    }
}