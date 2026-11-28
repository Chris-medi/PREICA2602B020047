package modelo;

public class Comida extends Producto {

    private final int calorias;

    public Comida(String nombre, double precio, int calorias) {
        super(nombre, precio);
        this.calorias = calorias;
    }

    @Override
    public String getCategoria() {
        return "Comida";
    }

    @Override
    protected String detalleExtra() {
        return calorias + " kcal";
    }
}
