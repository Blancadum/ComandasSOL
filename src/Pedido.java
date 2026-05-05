/**
 * FASE 2: Manejo de Excepciones
 * Pedido - Representa una comanda (conjunto de platos pedidos) con manejo de excepciones
 */
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import exceptions.*;

public class Pedido {
    private int id;
    private List<DetalleItem> items;
    private String estado;
    private LocalDateTime fecha;
    private String numeroComanda;

    // Constructor
    public Pedido(int id) {
        this.id = id;
        this.items = new ArrayList<>();
        this.estado = "PENDIENTE";
        this.fecha = LocalDateTime.now();
        this.numeroComanda = String.format("COMANDA-%03d", id);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNumeroComanda() {
        return numeroComanda;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public List<DetalleItem> getItems() {
        return items;
    }

    /**
     * Agrega un plato a la comanda
     * Lanza CantidadInvalidaException si la cantidad es <= 0 o > 100
     */
    public void agregarItem(Plato plato, int cantidad) throws CantidadInvalidaException {
        if (cantidad <= 0 || cantidad > 100) {
            throw new CantidadInvalidaException(cantidad);
        }

        if (plato == null) {
            throw new NullPointerException("El plato no puede ser nulo");
        }

        // Verificar si el plato ya existe
        for (DetalleItem item : items) {
            if (item.getPlato().getId() == plato.getId()) {
                // Aumentar cantidad si ya existe
                item.setCantidad(item.getCantidad() + cantidad);
                return;
            }
        }

        // Si no existe, agregar nuevo
        items.add(new DetalleItem(plato, cantidad));
    }

    /**
     * Calcula el subtotal de la comanda
     */
    public double calcularSubtotal() {
        double total = 0;
        for (DetalleItem item : items) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    /**
     * Cambia el estado de la comanda
     * Lanza EstadoInvalidoException si el estado no es válido
     * Lanza PedidoVacioException si la comanda está vacía
     */
    public void cambiarEstado(String nuevoEstado) throws EstadoInvalidoException, PedidoVacioException {
        if (items.isEmpty()) {
            throw new PedidoVacioException(id);
        }

        if (nuevoEstado == null || nuevoEstado.isEmpty()) {
            throw new EstadoInvalidoException("Error", "Estado inválido (nulo o vacío)");
        }

        String upper = nuevoEstado.toUpperCase();

        if (upper.equals("PENDIENTE") || upper.equals("EN_PREPARACION") ||
            upper.equals("LISTO") || upper.equals("PAGADO")) {
            this.estado = upper;
        } else {
            throw new EstadoInvalidoException(this.estado, upper);
        }
    }

    /**
     * Obtiene los detalles formateados de la comanda
     */
    public String getDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("╔════════════════════════════╗\n"));
        sb.append(String.format("║  %s - COMANDA %d  ║\n", numeroComanda, id));
        sb.append(String.format("╠════════════════════════════╣\n"));

        for (DetalleItem item : items) {
            sb.append(String.format("║ %dx %-18s %6.2f€║\n",
                item.getCantidad(), item.getPlato().getNombre(), item.calcularSubtotal()));
        }

        sb.append(String.format("╠════════════════════════════╣\n"));
        sb.append(String.format("║ SUBTOTAL: %18.2f€║\n", calcularSubtotal()));
        sb.append(String.format("║ Estado: %-19s║\n", estado));
        sb.append(String.format("╚════════════════════════════╝"));

        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("COMANDA %d - %s - Total: %.2f€", id, estado, calcularSubtotal());
    }
}
