/**
 * DetalleItem - Representa un item en un pedido
 * Mapea la relación: 1 Plato + N cantidad en un Pedido
 * Esto permite que Hibernate guarde correctamente en BD
 */

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Column;

@Entity  // ← Esta es una tabla en BD
@javax.persistence.Table(name = "detalle_items")
public class DetalleItem {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)  // ← Compatible con SQLite
    private int id;

    @ManyToOne  // ← Relación: muchos DetalleItems pueden referenciar 1 Plato
    private Plato plato;

    @Column(nullable = false)
    private int cantidad;

    // Constructor vacío (requerido por JPA)
    public DetalleItem() {
    }

    // Constructor con parámetros
    public DetalleItem(Plato plato, int cantidad) {
        this.plato = plato;
        this.cantidad = cantidad;
    }

    // Getters
    public int getId() {
        return id;
    }

    public Plato getPlato() {
        return plato;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Setters
    public void setPlato(Plato plato) {
        this.plato = plato;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Calcula el subtotal de este item (precio * cantidad)
     */
    public double calcularSubtotal() {
        return plato.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return cantidad + "x " + plato.getNombre() + " = " + calcularSubtotal() + "€";
    }
}
