package descuento;

public final class ReglasDescuento {

    private ReglasDescuento() {
    }

    // Regla del enunciado: total > 10 aplica 15%, si no 0%
    public static final ReglaDescuento POR_MONTO = total -> total > 10 ? total * 0.15 : 0;

    public static final ReglaDescuento SIN_DESCUENTO = total -> 0;

    public static ReglaDescuento porcentajeDesde(double minimo, double porcentaje) {
        return total -> total > minimo ? total * porcentaje : 0;
    }
}
