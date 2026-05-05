/**
 * Fase 1: OOP Básico - Restaurante
 * Gestiona el menú de platos y las comandas/pedidos
 * Es el conocido como Controlador.
 * AHORA INTEGRADO CON HIBERNATE Y BD
 */

import java.util.ArrayList;
import java.util.List;

public class Restaurante {
    private String nombre;
    private String propietario;
    private ArrayList<Plato> menu;
    private PedidoDAO pedidoDAO;  // ← Reemplaza ArrayList<Pedido>
    private int contadorPedidos;

    public Restaurante(String nombre, String propietario) {
        this.nombre = nombre;
        this.propietario = propietario;
        this.menu = new ArrayList<>();
        this.pedidoDAO = new PedidoDAO();  // ← Crea el DAO (conexión a BD)
        this.contadorPedidos = 0;
        System.out.println("✅ Restaurante creado y conectado a BD");
    }

    /**
     * Inicializa el menú con platos de ejemplo
     */
    public void inicializarPlatos() {
        // ENTRANTES
        menu.add(new Plato(1, "Tabla de Quesos", "Entrantes", 10.00));
        menu.add(new Plato(2, "Ensalada Fresca", "Entrantes", 8.50));
        menu.add(new Plato(3, "Camarones al Ajillo", "Entrantes", 12.00));

        // PLATOS PRINCIPALES
        menu.add(new Plato(4, "Carne a la Parrilla", "Platos Principales", 22.00));
        menu.add(new Plato(5, "Salmón a la Mantequilla", "Platos Principales", 20.00));
        menu.add(new Plato(6, "Pasta Fresca", "Platos Principales", 15.00));

        // BEBIDAS
        menu.add(new Plato(7, "Agua", "Bebidas", 1.50));
        menu.add(new Plato(8, "Refresco", "Bebidas", 2.50));
        menu.add(new Plato(9, "Vino Blanco", "Bebidas", 5.00));

        // POSTRES
        menu.add(new Plato(10, "Tiramisú", "Postres", 8.00));
        menu.add(new Plato(11, "Flan Casero", "Postres", 6.00));
        menu.add(new Plato(12, "Helado", "Postres", 7.00));
    }

    /**
     * Muestra el menú por categorías
     */
    public void mostrarMenu() {
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║       📋 MENÚ DEL RESTAURANTE  ║");
        System.out.println("╚════════════════════════════════╝");

        String[] categorias = {Constants.CAT_ENTRANTES, Constants.CAT_PRINCIPALES, Constants.CAT_BEBIDAS, Constants.CAT_POSTRES};
        for (String cat : categorias) {
            System.out.println("\n" + cat.toUpperCase());
            System.out.println("─".repeat(35));
            for (Plato p : menu) {
                if (p.getCategoria().equals(cat)) {
                    System.out.println(p.getInfo());
                }
            }
        }
        System.out.println();
    }

    /**
     * Busca un plato por ID
     */
    public Plato buscarPlato(int id) {
        for (Plato p : menu) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    /**
     * Crea una nueva comanda (y la guarda en BD)
     */
    public Pedido crearComanda() {
        contadorPedidos++;
        Pedido comanda = new Pedido(contadorPedidos);
        pedidoDAO.guardarPedido(comanda);  // ← Guarda en BD en lugar de ArrayList
        return comanda;
    }

    /**
     * Obtiene una comanda por ID (desde BD)
     */
    public Pedido obtenerComanda(int id) {
        return pedidoDAO.obtenerPedidoPorId(id);  // ← Busca en BD
    }

    /**
     * Obtiene las comandas por estado (desde BD)
     */
    public List<Pedido> obtenerPorEstado(String estado) {
        return pedidoDAO.obtenerPedidosPorEstado(estado.toUpperCase());  // ← Busca en BD
    }

    /**
     * Muestra todas las comandas (desde BD)
     */
    public void mostrarComandas() {
        List<Pedido> pedidos = pedidoDAO.obtenerTodosPedidos();  // ← Obtiene de BD

        if (pedidos == null || pedidos.isEmpty()) {
            System.out.println("No hay comandas registradas");
            return;
        }
        System.out.println("\n=== TODAS LAS COMANDAS ===");
        for (Pedido p : pedidos) {
            System.out.println(p);
        }
    }

    /**
     * Muestra comandas pendientes (desde BD)
     */
    public void mostrarPendientes() {
        List<Pedido> pendientes = obtenerPorEstado("PENDIENTE");  // ← Usa BD
        if (pendientes == null || pendientes.isEmpty()) {
            System.out.println("No hay comandas pendientes");
            return;
        }
        System.out.println("\n=== COMANDAS PENDIENTES ===");
        for (Pedido p : pendientes) {
            System.out.println(p);
        }
    }

    /**
     * Alias para inicializarPlatos() (Main lo espera con este nombre)
     */
    public void inicializarMenu() {
        inicializarPlatos();
    }

    /**
     * Registra un nuevo pedido en la BD (usando DAO)
     */
    public void registrarPedido(Pedido p) {
        if (p != null) {
            pedidoDAO.guardarPedido(p);  // ← Guarda en BD, no en ArrayList
        }
    }

    /**
     * Muestra los pedidos activos (pendientes desde BD)
     */
    public void verPedidosActivos() {
        List<Pedido> activos = obtenerPorEstado("PENDIENTE");  // ← Usa BD
        if (activos == null || activos.isEmpty()) {
            System.out.println("No hay pedidos activos");
            return;
        }
        System.out.println("\n=== PEDIDOS ACTIVOS ===");
        for (Pedido p : activos) {
            System.out.println(p);
        }
    }

    /**
     * Cambia el estado de un pedido
     */
    public void cambiarEstadoPedido(int id, String nuevoEstado) {
        Pedido p = obtenerComanda(id);
        if (p != null) {
            if (p.cambiarEstado(nuevoEstado)) {
                System.out.println("✅ Estado actualizado a: " + nuevoEstado);
            } else {
                System.out.println("❌ Estado inválido. Usa: PENDIENTE, EN_PREPARACION, LISTO o PAGADO");
            }
        } else {
            System.out.println("❌ Comanda no encontrada");
        }
    }

    /**
     * Marca un pedido como PAGADO
     */
    public void cobrarPedido(int id) {
        Pedido p = obtenerComanda(id);
        if (p != null) {
            if (p.cambiarEstado("PAGADO")) {
                System.out.println("✅ Pedido cobrado: " + p.getNumeroComanda());
            } else {
                System.out.println("❌ No se pudo cobrar el pedido");
            }
        } else {
            System.out.println("❌ Comanda no encontrada");
        }
    }

    /**
     * Calcula el total de recaudación (solo pedidos PAGADO desde BD)
     */
    public double calcularRecaudacion() {
        double total = 0;
        List<Pedido> pagados = pedidoDAO.obtenerPedidosPorEstado("PAGADO");  // ← Desde BD

        if (pagados != null) {
            for (Pedido p : pagados) {
                total += p.calcularSubtotal();
            }
        }
        return total;
    }

    /**
     * Obtiene todas las comandas (desde BD)
     */
    public List<Pedido> getPedidos() {
        return pedidoDAO.obtenerTodosPedidos();  // ← Desde BD
    }

    public String getNombre() {
        return nombre;
    }

    public String getPropietario() {
        return propietario;
    }
}
