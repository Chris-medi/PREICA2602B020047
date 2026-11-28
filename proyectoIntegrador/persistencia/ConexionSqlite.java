package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.ResultadoConexion;

public class ConexionSqlite implements ConexionBD {

    private static final String DRIVER = "org.sqlite.JDBC";
    private final String url;

    public ConexionSqlite(String url) {
        this.url = url;
    }

    @Override
    public ResultadoConexion probar() {
        try {
            Class.forName(DRIVER);
            try (Connection conexion = DriverManager.getConnection(url);
                 Statement sentencia = conexion.createStatement();
                 ResultSet resultado = sentencia.executeQuery("SELECT sqlite_version()")) {

                String version = resultado.next() ? resultado.getString(1) : "desconocida";
                return ResultadoConexion.exito("Conexion a SQLite establecida (version " + version
                        + "). La conexion se cerro de forma automatica.");
            }
        } catch (ClassNotFoundException e) {
            return ResultadoConexion.fallo("No se encontro el driver JDBC (" + e.getMessage()
                    + "). Agregue lib/sqlite-jdbc.jar al classpath.");
        } catch (SQLException e) {
            return ResultadoConexion.fallo("No fue posible conectar a la base de datos: "
                    + e.getMessage() + " (SQLState: " + e.getSQLState() + ")");
        }
    }
}
