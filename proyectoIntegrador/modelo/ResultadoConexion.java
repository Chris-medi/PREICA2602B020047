package modelo;

public record ResultadoConexion(boolean exitoso, String mensaje) {

    public static ResultadoConexion exito(String mensaje) {
        return new ResultadoConexion(true, mensaje);
    }

    public static ResultadoConexion fallo(String mensaje) {
        return new ResultadoConexion(false, mensaje);
    }

    public String comoTexto() {
        return (exitoso ? "[OK] " : "[ERROR] ") + mensaje;
    }
}
