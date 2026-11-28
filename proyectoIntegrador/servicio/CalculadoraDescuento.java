package servicio;

import descuento.ReglaDescuento;
import java.util.List;
import modelo.Producto;
import modelo.ResultadoDescuento;

public class CalculadoraDescuento {

    private final ReglaDescuento regla;

    public CalculadoraDescuento(ReglaDescuento regla) {
        this.regla = regla;
    }

    public ResultadoDescuento calcular(double monto) {
        if (monto < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        double descuento = regla.calcular(monto);
        return new ResultadoDescuento(monto, descuento, monto - descuento);
    }

    public ResultadoDescuento calcular(List<Producto> productos) {
        double total = productos.stream().mapToDouble(Producto::getPrecio).sum();
        return calcular(total);
    }
}
