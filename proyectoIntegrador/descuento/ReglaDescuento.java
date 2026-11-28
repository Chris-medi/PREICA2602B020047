package descuento;

@FunctionalInterface
public interface ReglaDescuento {

    // Devuelve el valor a descontar sobre el total
    double calcular(double total);
}
