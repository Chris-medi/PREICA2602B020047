package modelo;

public abstract class Producto {

    private final String nombre;
    private final double precio;

    protected Producto(String nombre, double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public abstract String getCategoria();

    protected abstract String detalleExtra();

    public String describir() {
        return String.format("[%s] %s - $%.2f (%s)", getCategoria(), nombre, precio, detalleExtra());
    }
}
