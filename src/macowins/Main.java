package macowins;

import macowins.modelo.prenda.*;
import macowins.modelo.venta.*;
import macowins.modelo.pago.*;
import macowins.modelo.sistema.Macowins;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Prenda camisa = new Prenda(1000, "camisa", new Promocion(200));
        Prenda pantalon = new Prenda(2000, "pantalon", new Nueva());

        ItemVenta item1 = new ItemVenta(camisa, 2);
        ItemVenta item2 = new ItemVenta(pantalon, 1);

        Venta venta = new Venta(
                Arrays.asList(i1, i2),
                "2026-04-10",
                new Tarjeta(3, 50)
        );

        Macowins sistema = new Macowins();
        sistema.registrarVenta(venta);

        System.out.println("Ganancia: " + sistema.gananciasDelDia("2026-04-10"));
    }
}