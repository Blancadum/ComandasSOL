/**
 * PedidoDAO - Data Access Object
 * Maneja TODAS las operaciones de Pedidos en la BD
 * (CRUD: Create, Read, Update, Delete)
 */

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

public class PedidoDAO {
    private SessionFactory sessionFactory;

    /**
     * Constructor que recibe la SessionFactory
     */
    public PedidoDAO() {
        this.sessionFactory = HibernateUtil.getSessionFactory();
    }

    // ═══════════════════════════════════════════════════════════════
    // CREATE - Guardar un nuevo pedido
    // ═══════════════════════════════════════════════════════════════
    /**
     * Guarda un nuevo pedido en la BD
     * @param pedido el pedido a guardar
     * @return true si se guardó, false si hubo error
     */
    public boolean guardarPedido(Pedido pedido) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            session.beginTransaction();

            // Guarda el pedido en BD
            session.save(pedido);

            session.getTransaction().commit();
            System.out.println("✅ Pedido guardado en BD");
            return true;

        } catch (Exception e) {
            System.out.println("❌ Error al guardar pedido: " + e.getMessage());
            if (session != null) {
                session.getTransaction().rollback();
            }
            return false;

        } finally {
            if (session != null) {
                session.close();  // ← Siempre cerrar la sesión
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // READ - Obtener pedidos
    // ═══════════════════════════════════════════════════════════════
    /**
     * Obtiene un pedido por ID
     * @param id el ID del pedido
     * @return el Pedido o null si no existe
     */
    public Pedido obtenerPedidoPorId(int id) {
        Session session = null;
        try {
            session = sessionFactory.openSession();

            // Busca el pedido por ID
            Pedido pedido = session.get(Pedido.class, id);

            return pedido;

        } catch (Exception e) {
            System.out.println("❌ Error al obtener pedido: " + e.getMessage());
            return null;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    /**
     * Obtiene TODOS los pedidos de la BD
     * @return Lista de todos los pedidos
     */
    public List<Pedido> obtenerTodosPedidos() {
        Session session = null;
        try {
            session = sessionFactory.openSession();

            // HQL (Hibernate Query Language) - similar a SQL
            Query<Pedido> query = session.createQuery("FROM Pedido", Pedido.class);
            List<Pedido> pedidos = query.getResultList();

            return pedidos;

        } catch (Exception e) {
            System.out.println("❌ Error al obtener pedidos: " + e.getMessage());
            return null;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    /**
     * Obtiene pedidos por estado
     * @param estado el estado a filtrar (PENDIENTE, EN_PREPARACION, LISTO, PAGADO)
     * @return Lista de pedidos con ese estado
     */
    public List<Pedido> obtenerPedidosPorEstado(String estado) {
        Session session = null;
        try {
            session = sessionFactory.openSession();

            // HQL con WHERE
            Query<Pedido> query = session.createQuery(
                "FROM Pedido WHERE estado = :estado",
                Pedido.class
            );
            query.setParameter("estado", estado);

            List<Pedido> pedidos = query.getResultList();

            return pedidos;

        } catch (Exception e) {
            System.out.println("❌ Error al obtener pedidos: " + e.getMessage());
            return null;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // UPDATE - Actualizar un pedido
    // ═══════════════════════════════════════════════════════════════
    /**
     * Actualiza un pedido en la BD
     * @param pedido el pedido con datos actualizados
     * @return true si se actualizó, false si hubo error
     */
    public boolean actualizarPedido(Pedido pedido) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            session.beginTransaction();

            // Actualiza el pedido
            session.update(pedido);

            session.getTransaction().commit();
            System.out.println("✅ Pedido actualizado en BD");
            return true;

        } catch (Exception e) {
            System.out.println("❌ Error al actualizar pedido: " + e.getMessage());
            if (session != null) {
                session.getTransaction().rollback();
            }
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // DELETE - Eliminar un pedido
    // ═══════════════════════════════════════════════════════════════
    /**
     * Elimina un pedido de la BD
     * @param id el ID del pedido a eliminar
     * @return true si se eliminó, false si hubo error
     */
    public boolean eliminarPedido(int id) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            session.beginTransaction();

            // Obtén el pedido
            Pedido pedido = session.get(Pedido.class, id);

            if (pedido != null) {
                session.delete(pedido);
                session.getTransaction().commit();
                System.out.println("✅ Pedido eliminado de BD");
                return true;
            } else {
                System.out.println("❌ Pedido no encontrado");
                return false;
            }

        } catch (Exception e) {
            System.out.println("❌ Error al eliminar pedido: " + e.getMessage());
            if (session != null) {
                session.getTransaction().rollback();
            }
            return false;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    /**
     * Obtiene la cantidad de pedidos guardados
     * @return número de pedidos
     */
    public long contar() {
        Session session = null;
        try {
            session = sessionFactory.openSession();

            Query<Long> query = session.createQuery(
                "SELECT COUNT(*) FROM Pedido",
                Long.class
            );

            Long count = query.uniqueResult();

            return count != null ? count : 0;

        } catch (Exception e) {
            System.out.println("❌ Error al contar pedidos: " + e.getMessage());
            return 0;

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}
