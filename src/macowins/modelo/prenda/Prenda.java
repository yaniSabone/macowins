package macowins.modelo.prenda;

public class Prenda {

    private double precioBase;
    private String tipo;
    private EstadoPrenda estado;

    public Prenda(double precioBase, String tipo, EstadoPrenda estado) {
        this.precioBase = precioBase;
        this.tipo = tipo;
        this.estado = estado;
    }

    public double precio() {
        return estado.calcularPrecio(precioBase);
    }
}