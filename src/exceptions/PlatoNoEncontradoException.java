package exceptions;

/**
 * FASE 2: Excepciones Personalizadas
 * PlatoNoEncontradoException - Se lanza cuando un plato no existe en el menú
 */
public class PlatoNoEncontradoException extends Exception {
    private int id;

    public PlatoNoEncontradoException(String mensaje) {
        super(mensaje);
        this.id = -1;
    }

    public PlatoNoEncontradoException(int id) {
        super("❌ El plato con ID " + id + " no existe en el menú");
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
