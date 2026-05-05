/**
 * Fase 1: OOP Básico - Plato
 * Representa un item del menú del restaurante
 * Ahora mapeado a BD con Hibernate
 */

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;
import javax.persistence.Column;

@Entity  // ← Le dice a Hibernate: "Esta clase es una tabla en BD"
@Table(name = "platos")  // ← Nombre de la tabla en BD
public class Plato {
    @Id  // ← Esta es la clave primaria (primary key)
    private int id;

    @Column(nullable = false)  // ← Campo obligatorio en BD
    private String nombre;

    @Column(nullable = false)  // ← Campo obligatorio
    private String categoria;  // Entrantes, Platos Principales, Bebidas, Postres

    @Column(nullable = false)  // ← Campo obligatorio
    private double precio;

    public Plato(int id, String nombre, String categoria, double precio) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del plato no puede estar vacío");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public String getInfo() {
        return String.format("[%d] %s (%.2f€)", id, nombre, precio);
    }

    @Override
    public String toString() {
        return getInfo();
    }
}
