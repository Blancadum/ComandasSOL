import java.util.Scanner;
import java.util.List;

import test.java.Examen1;

public class Main {
    public static void main(String[] args) {
        // Crea el restaurante con nombre y propietario
        Restaurante miRestaurante = new Restaurante("La Bella Italia", "Giuseppe");
        miRestaurante.inicializarMenu(); // Carga los platos disponibles
        
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println(Constants.APP_TITULO);
            System.out.println(Constants.MENU_OPCION_1);
            System.out.println(Constants.MENU_OPCION_2);
            System.out.println(Constants.MENU_OPCION_3);
            System.out.println(Constants.MENU_OPCION_4);
            System.out.println(Constants.MENU_OPCION_5);
            System.out.println(Constants.MENU_OPCION_6);
            System.out.println(Constants.MENU_OPCION_7);
            System.out.print(Constants.PROMPT_SELECCION);

            try {
                int opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1: miRestaurante.mostrarMenu(); break;
                    case 2: gestionarNuevaComanda(miRestaurante, scanner); break;
                    case 3: miRestaurante.verPedidosActivos(); break;
                    case 4: listarTodosPedidosRealizados(miRestaurante); break;  // ← NUEVO
                    case 5: verEstadisticasRestaurante(miRestaurante); break;
                    case 6: new Examen1().iniciar(); break;
                    case 7: salir = true; break;
                    default: System.out.println(Constants.ERROR_OPCION_INVALIDA);
                }
            } catch (NumberFormatException e) {
                System.out.println(Constants.ERROR_INPUT_NUMERICO);
            }
        }
        scanner.close();
    };

    private static void gestionarNuevaComanda(Restaurante restaurante, Scanner scanner) {
        System.out.print(Constants.PROMPT_MESA);
        int mesa = Integer.parseInt(scanner.nextLine());
        Pedido nuevoPedido = new Pedido(mesa); // Usamos la mesa como ID o parte de él
        
        restaurante.mostrarMenu();
        System.out.print(Constants.PROMPT_ID_PLATO);
        int idPlato = Integer.parseInt(scanner.nextLine());
        System.out.print(Constants.PROMPT_CANTIDAD);
        int cantidad = Integer.parseInt(scanner.nextLine());
        
        Plato p = restaurante.buscarPlato(idPlato);
        if (p != null) {
            nuevoPedido.agregarItem(p, cantidad);
            restaurante.registrarPedido(nuevoPedido);
            System.out.println(Constants.MSG_EXITO_REGISTRO + Constants.CABECERA_COMANDAS);
        } else {
            System.out.println(Constants.ERROR_PLATO_NO_ENCONTRADO);
        }
    }

    private static void verEstadisticasRestaurante(Restaurante restaurante) {
        System.out.println(Constants.CABECERA_CAJA);
        System.out.println(Constants.TICKET_TOTAL + restaurante.calcularRecaudacion() + "€");
    }

    /**
     * Método NUEVO para listar TODOS los pedidos realizados (desde BD)
     * Incluye pedidos en cualquier estado: PENDIENTE, EN_PREPARACION, LISTO, PAGADO
     */
    private static void listarTodosPedidosRealizados(Restaurante restaurante) {
        // Obtiene TODOS los pedidos de la BD
        List<Pedido> todosPedidos = restaurante.getPedidos();

        // Validación
        if (todosPedidos == null || todosPedidos.isEmpty()) {
            System.out.println("\n❌ No hay pedidos registrados en la BD");
            return;
        }

        // Encabezado
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      📊 TODOS LOS PEDIDOS REALIZADOS       ║");
        System.out.println("║         (Historial desde la BD)            ║");
        System.out.println("╠════════════════════════════════════════════╣");

        // Mostrar estadísticas generales
        System.out.println("║ Total de pedidos: " + todosPedidos.size());
        System.out.println("╠════════════════════════════════════════════╣");

        // Listar cada pedido con sus detalles
        int contador = 1;
        for (Pedido p : todosPedidos) {
            System.out.println("\n[" + contador + "] " + p.getNumeroComanda() + " - " + p.getEstado());
            System.out.println("    Fecha: " + p.getFecha());
            System.out.println("    Items: " + p.getItems().size());
            System.out.println("    Total: " + String.format("%.2f€", p.calcularSubtotal()));
            contador++;
        }

        // Pie
        System.out.println("\n╚════════════════════════════════════════════╝");

        // Estadísticas finales
        System.out.println("\n📈 RESUMEN:");
        System.out.println("  • Total pedidos: " + todosPedidos.size());
        System.out.println("  • Ingresos (PAGADO): " + String.format("%.2f€", restaurante.calcularRecaudacion()));

        // Desglose por estado
        long pendientes = todosPedidos.stream()
                .filter(p -> "PENDIENTE".equals(p.getEstado()))
                .count();
        long preparacion = todosPedidos.stream()
                .filter(p -> "EN_PREPARACION".equals(p.getEstado()))
                .count();
        long listos = todosPedidos.stream()
                .filter(p -> "LISTO".equals(p.getEstado()))
                .count();
        long pagados = todosPedidos.stream()
                .filter(p -> "PAGADO".equals(p.getEstado()))
                .count();

        System.out.println("\n  Desglose por estado:");
        System.out.println("    ⏳ PENDIENTE: " + pendientes);
        System.out.println("    🍳 EN_PREPARACION: " + preparacion);
        System.out.println("    ✅ LISTO: " + listos);
        System.out.println("    💰 PAGADO: " + pagados);
    }
}