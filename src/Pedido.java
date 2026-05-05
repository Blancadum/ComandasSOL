/**
 * Fase 1: OOP Básico - Pedido
 * Representa una comanda (conjunto de platos pedidos)
 * Ahora mapeado a BD con Hibernate usando DetalleItem
 */

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.OneToMany;
import javax.persistence.CascadeType;
import javax.persistence.FetchType;

@Entity  // ← Indica que es una tabla en BD
@Table(name = "pedidos")  // ← Nombre de la tabla
public class Pedido {
    @Id  // ← Clave primaria
    private int id;

    // ← Relación OneToMany: 1 Pedido tiene muchos DetalleItems
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<DetalleItem> items;

    @Column(nullable = false)  // ← Campo obligatorio
    private String estado;                   // PENDIENTE, EN_PREPARACION, LISTO, PAGADO

    @Column(nullable = false)  // ← Campo obligatorio
    private LocalDateTime fecha;

    @Column(nullable = false)  // ← Campo obligatorio
    private String numeroComanda;

    // Constructor vacío (requerido por JPA)
    public Pedido() {
        this.items = new ArrayList<>();
        this.estado = "PENDIENTE";
        this.fecha = LocalDateTime.now();
    }

    public Pedido(int id) {
        this();
        this.id = id;
        this.numeroComanda = String.format("COMANDA-%03d", id);
    }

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
     * @param plato el plato a agregar
     * @param cantidad cantidad de unidades
     * @return true si se agregó, false si no
     */
    public boolean agregarItem(Plato plato, int cantidad) {
        if (plato == null || cantidad <= 0) {
            return false;
        }

        // Verificar si el plato ya existe
        for (DetalleItem item : items) {
            if (item.getPlato().getId() == plato.getId()) {
                // Aumentar cantidad si ya existe
                item.setCantidad(item.getCantidad() + cantidad);
                return true;
            }
        }

        // Si no existe, agregar nuevo
        items.add(new DetalleItem(plato, cantidad));
        return true;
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
     */
    public boolean cambiarEstado(String nuevoEstado) {
        // Valida que el estado no sea null o vacío
        if (nuevoEstado == null || nuevoEstado.isEmpty()) {
            return false; // Rechaza cambio si está inválido
        }

        // Convierte a MAYÚSCULAS para evitar "pendiente" vs "PENDIENTE"
        String upper = nuevoEstado.toUpperCase();

        // Verifica si es uno de los 4 estados permitidos
        if (upper.equals("PENDIENTE") || upper.equals("EN_PREPARACION") || upper.equals("LISTO") || upper.equals("PAGADO")) {
            this.estado = upper; // Guarda el nuevo estado
            return true; // Cambio exitoso
        }

        return false; // Si no coincide con ningún estado válido, rechaza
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
