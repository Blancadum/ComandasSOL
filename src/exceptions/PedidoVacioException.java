package exceptions;

/**
 * FASE 2: Excepciones Personalizadas
 * PedidoVacioException - Se lanza cuando intentamos cambiar estado de un pedido sin items
 */
public class PedidoVacioException extends Exception {
    private int idPedido;

    public PedidoVacioException(int id) {
        super("❌ No se puede cambiar estado: La comanda #" + id + " está vacía (sin items)");
        this.idPedido = id;
    }

    public int getIdPedido() {
        return idPedido;
    }
}
