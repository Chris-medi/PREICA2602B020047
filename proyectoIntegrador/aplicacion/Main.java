package aplicacion;

import descuento.ReglasDescuento;
import javax.swing.SwingUtilities;
import persistencia.ConexionBD;
import persistencia.ConexionSqlite;
import servicio.CalculadoraDescuento;
import servicio.Catalogo;
import vista.VentanaDescuento;

public class Main {

    private static final String URL_BD = "jdbc:sqlite:tienda.db";

    public static void main(String[] args) {
        String url = args.length > 0 ? args[0] : URL_BD;
        ConexionBD conexion = new ConexionSqlite(url);
        CalculadoraDescuento calculadora = new CalculadoraDescuento(ReglasDescuento.POR_MONTO);

        SwingUtilities.invokeLater(() -> {
            VentanaDescuento ventana = new VentanaDescuento(calculadora);
            ventana.mostrarConexion(conexion.probar());
            ventana.mostrarCatalogo(new Catalogo().obtenerProductos());
            ventana.setVisible(true);
        });
    }
}
