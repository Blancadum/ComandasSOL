/**
 * Clase auxiliar para gestionar Hibernate
 * Proporciona métodos para obtener la SessionFactory y abrir sesiones
 */

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    // SessionFactory es un objeto pesado (lento de crear)
    // Por eso lo creamos UNA SOLA VEZ y lo reutilizamos
    private static SessionFactory sessionFactory = null;

    /**
     * Obtiene (o crea) la SessionFactory
     * Esta es la "puerta" para conectarse a la BD
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                // Lee el archivo hibernate.cfg.xml
                Configuration config = new Configuration();
                config.configure("hibernate.cfg.xml");

                // Crea la SessionFactory (la conexión a BD)
                sessionFactory = config.buildSessionFactory();

                System.out.println("✅ Conexión a BD establecida");
            } catch (Exception e) {
                System.out.println("❌ Error al conectar a BD:");
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }

    /**
     * Cierra la SessionFactory cuando se apaga la aplicación
     */
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
            System.out.println("✅ BD cerrada correctamente");
        }
    }
}
