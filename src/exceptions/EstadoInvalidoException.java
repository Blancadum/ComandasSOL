package exceptions;

/**
 * FASE 2: Excepciones Personalizadas
 * EstadoInvalidoException - Se lanza cuando intentamos cambiar a un estado inválido
 */
public class EstadoInvalidoException extends Exception {
    private String estadoActual;
    private String estadoSolicitado;

    public EstadoInvalidoException(String mensaje) {
        super(mensaje);
        this.estadoActual = "";
        this.estadoSolicitado = "";
    }

    public EstadoInvalidoException(String actual, String solicitado) {
        super("❌ No se puede cambiar de \"" + actual + "\" a \"" + solicitado + "\". " +
              "Estados válidos: PENDIENTE, EN_PREPARACION, LISTO, PAGADO");
        this.estadoActual = actual;
        this.estadoSolicitado = solicitado;
    }

    public String getEstadoActual() {
        return estadoActual;
    }

    public String getEstadoSolicitado() {
        return estadoSolicitado;
    }
}
