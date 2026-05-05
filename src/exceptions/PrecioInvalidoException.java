package exceptions;

/**
 * FASE 2: Excepciones Personalizadas
 * PrecioInvalidoException - Se lanza cuando el precio es <= 0
 */
public class PrecioInvalidoException extends Exception {
    private double precioIngresado;

    public PrecioInvalidoException(double precio) {
        super("❌ Precio inválido: " + String.format("%.2f€", precio) +
              ". El precio debe ser mayor a 0");
        this.precioIngresado = precio;
    }

    public double getPrecioIngresado() {
        return precioIngresado;
    }
}
