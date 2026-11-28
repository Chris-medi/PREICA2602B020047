package servicio;

import java.util.List;
import modelo.Bebida;
import modelo.Comida;
import modelo.Producto;

public class Catalogo {

    public List<Producto> obtenerProductos() {
        return List.of(
                new Bebida("Cafe americano", 3.50, 250),
                new Bebida("Jugo de naranja", 4.20, 350),
                new Comida("Sandwich de pollo", 8.90, 520),
                new Comida("Ensalada cesar", 7.40, 310));
    }
}
