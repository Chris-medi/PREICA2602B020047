package modelo;

public record ResultadoDescuento(double montoOriginal, double descuento, double montoFinal) {

    public String comoTexto() {
        return String.format("Monto ingresado: $%.2f%nDescuento:       $%.2f%nTotal a pagar:   $%.2f",
                montoOriginal, descuento, montoFinal);
    }
}
