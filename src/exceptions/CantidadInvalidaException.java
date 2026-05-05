package exceptions;

/**
 * FASE 2: Excepciones Personalizadas
 * CantidadInvalidaException - Se lanza cuando la cantidad es <= 0 o > 100
 */
public class CantidadInvalidaException extends Exception {
    private int cantidadIngresada;

    public CantidadInvalidaException(int cantidad) {
        super("❌ Cantidad inválida: " + cantidad +
              ". Debe ser mayor a 0 y menor a 100");
        this.cantidadIngresada = cantidad;
    }

    public int getCantidadIngresada() {
        return cantidadIngresada;
    }
}
