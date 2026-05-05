# 📂 Navegación
  > **🏠 [Proyecto Principal](https://github.com/Blancadum/ComandasSOL)**
  >
  > - ✅ [Fase 1](https://github.com/Blancadum/ComandasSOL-fase1)
  > - ✅ [Fase 2](https://github.com/Blancadum/ComandasSOL-fase2)
  > - ✅ [Fase 3](https://github.com/Blancadum/ComandasSOL-fase3)
  > - ✅ [Fase 4](https://github.com/Blancadum/ComandasSOL-fase4)
  > - 🔄 [Fase 5](https://github.com/Blancadum/ComandasSOL-fase5)

# 🔴 FASE 5: JDBC y Bases de Datos

## 📚 Objetivo de Esta Fase

Aprender a **conectar aplicaciones Java a bases de datos reales** usando:
- ✅ JDBC: Connection, Statement, ResultSet, PreparedStatement
- ✅ SQL: CREATE TABLE, INSERT, SELECT, WHERE
- ✅ Implementaciones DAO con JDBC (MenuDAOJDBC, PedidoDAOJDBC)
- ✅ SQLite como BD local
- ✅ Transacciones ACID y claves foráneas

---

## 🎯 Problema: Persistencia Real

En **Fase 4**, los datos se **pierden al cerrar el programa**:

```java
// ❌ FASE 4: En memoria, datos perdidos
public class MenuDAOMemory implements IMenuDAO {
    private HashMap<Integer, Plato> menu = new HashMap<>();
    // Los datos se pierden cuando cierras el programa
}
```

En **Fase 5**, guardamos en **base de datos real**:

```java
// ✅ FASE 5: Persistencia en BD
public class MenuDAOJDBC implements IMenuDAO {
    private Connection conexion;

    @Override
    public void agregarPlato(Plato plato) {
        String sql = "INSERT INTO platos (id, nombre, categoria, precio) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, plato.getId());
        ps.setString(2, plato.getNombre());
        ps.setString(3, plato.getCategoria());
        ps.setDouble(4, plato.getPrecio());
        ps.executeUpdate();  // Guardar en BD
    }
}
```

---

## 🗄️ Schema SQL

Crear las tablas en SQLite:

```sql
-- Tabla de platos
CREATE TABLE platos (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL,
    categoria TEXT NOT NULL,
    precio REAL NOT NULL,
    disponible BOOLEAN DEFAULT TRUE
);

-- Tabla de pedidos
CREATE TABLE pedidos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    numero_comanda TEXT NOT NULL UNIQUE,
    estado TEXT NOT NULL,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de items del pedido (relación M:N)
CREATE TABLE items_pedido (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_pedido INTEGER NOT NULL,
    id_plato INTEGER NOT NULL,
    cantidad INTEGER NOT NULL,
    precio_unitario REAL NOT NULL,
    FOREIGN KEY (id_pedido) REFERENCES pedidos(id),
    FOREIGN KEY (id_plato) REFERENCES platos(id)
);

-- Tabla de ventas
CREATE TABLE ventas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_pedido INTEGER NOT NULL,
    total_pagado REAL NOT NULL,
    metodo_pago TEXT,
    hora_completado DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_pedido) REFERENCES pedidos(id)
);

-- Índices para optimizar búsquedas
CREATE INDEX idx_estado ON pedidos(estado);
CREATE INDEX idx_categoria ON platos(categoria);
```

---

## 🔌 JDBC: Conceptos Clave

### 1. **Connection**

Establece conexión con la BD:

```java
String url = "jdbc:sqlite:restaurante.db";
Connection conexion = DriverManager.getConnection(url);
```

### 2. **PreparedStatement**

Ejecuta SQL preveniendo SQL injection:

```java
String sql = "INSERT INTO platos (nombre, precio) VALUES (?, ?)";
PreparedStatement ps = conexion.prepareStatement(sql);
ps.setString(1, "Ensalada");     // ? -> Ensalada
ps.setDouble(2, 8.50);           // ? -> 8.50
ps.executeUpdate();              // Guardar en BD
```

### 3. **ResultSet**

Recupera resultados de SELECT:

```java
String sql = "SELECT * FROM platos WHERE categoria = ?";
PreparedStatement ps = conexion.prepareStatement(sql);
ps.setString(1, "Entrantes");
ResultSet rs = ps.executeQuery();

while (rs.next()) {
    int id = rs.getInt("id");
    String nombre = rs.getString("nombre");
    double precio = rs.getDouble("precio");
    System.out.println(id + " " + nombre + " " + precio);
}
```

---

## 💾 Clase ConexionBD

Gestor centralizado de conexiones:

```java
import java.sql.*;

public class ConexionBD {
    private static final String URL = "jdbc:sqlite:restaurante.db";
    private static Connection conexion;

    /**
     * Obtiene conexión a BD (la crea si no existe)
     */
    public static Connection obtenerConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(URL);
        }
        return conexion;
    }

    /**
     * Crea las tablas si no existen
     */
    public static void crearTablas() throws SQLException {
        Connection conn = obtenerConexion();
        Statement stmt = conn.createStatement();

        // Tabla platos
        stmt.execute(
            "CREATE TABLE IF NOT EXISTS platos (" +
            "id INTEGER PRIMARY KEY," +
            "nombre TEXT NOT NULL," +
            "categoria TEXT NOT NULL," +
            "precio REAL NOT NULL" +
            ")"
        );

        // Tabla pedidos
        stmt.execute(
            "CREATE TABLE IF NOT EXISTS pedidos (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "numero_comanda TEXT NOT NULL UNIQUE," +
            "estado TEXT NOT NULL," +
            "fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP" +
            ")"
        );

        // ... más tablas ...

        stmt.close();
    }

    /**
     * Cierra conexión
     */
    public static void cerrar() throws SQLException {
        if (conexion != null && !conexion.isClosed()) {
            conexion.close();
        }
    }
}
```

---

## 📦 MenuDAOJDBC

Implementación DAO usando JDBC:

```java
import java.sql.*;
import java.util.*;

public class MenuDAOJDBC implements IMenuDAO {
    private Connection conexion;

    public MenuDAOJDBC() throws SQLException {
        this.conexion = ConexionBD.obtenerConexion();
    }

    @Override
    public void agregarPlato(Plato plato) throws SQLException {
        String sql = "INSERT INTO platos (id, nombre, categoria, precio) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, plato.getId());
        ps.setString(2, plato.getNombre());
        ps.setString(3, plato.getCategoria());
        ps.setDouble(4, plato.getPrecio());
        ps.executeUpdate();
    }

    @Override
    public Plato obtenerPlato(int id) throws SQLException {
        String sql = "SELECT * FROM platos WHERE id = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Plato(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("categoria"),
                rs.getDouble("precio")
            );
        }
        return null;
    }

    @Override
    public List<Plato> obtenerTodos() throws SQLException {
        List<Plato> platos = new ArrayList<>();
        String sql = "SELECT * FROM platos";
        Statement stmt = conexion.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            platos.add(new Plato(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("categoria"),
                rs.getDouble("precio")
            ));
        }
        return platos;
    }

    @Override
    public List<Plato> obtenerPorCategoria(String categoria) throws SQLException {
        List<Plato> platos = new ArrayList<>();
        String sql = "SELECT * FROM platos WHERE categoria = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, categoria);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            platos.add(new Plato(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("categoria"),
                rs.getDouble("precio")
            ));
        }
        return platos;
    }
}
```

---

## ❓ Preguntas y Respuestas

### P1: ¿Qué es JDBC?
**R:** Es la **Java Database Connectivity API**. Permite conectar aplicaciones Java a bases de datos y ejecutar SQL.

### P2: ¿Qué es PreparedStatement?
**R:** Una versión segura de Statement que previene **SQL injection**. Los parámetros se marcan con `?` y se asignan separadamente.

```java
// ❌ SQL Injection
String sql = "SELECT * FROM platos WHERE nombre = '" + nombre + "'";
// Si nombre = "'; DROP TABLE platos; --" ¡PELIGRO!

// ✅ PreparedStatement (seguro)
String sql = "SELECT * FROM platos WHERE nombre = ?";
ps.setString(1, nombre);  // Los caracteres especiales se escapan automáticamente
```

### P3: ¿Cuál es la diferencia entre executeUpdate() y executeQuery()?
**R:**
- **executeUpdate()**: Para INSERT, UPDATE, DELETE (modifica datos)
- **executeQuery()**: Para SELECT (recupera datos)

### P4: ¿Qué es una clave foránea?
**R:** Una referencia de una tabla a otra. Ejemplo: `items_pedido.id_pedido` referencia `pedidos.id`. Garantiza integridad referencial.

### P5: ¿Qué es AUTOINCREMENT?
**R:** La BD genera automáticamente el ID incrementado. Útil para pedidos, ventas, etc.

```sql
CREATE TABLE pedidos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,  -- BD genera IDs
    ...
);
```

### P6: ¿Cómo recupero un valor generado por AUTOINCREMENT?
**R:**
```java
String sql = "INSERT INTO pedidos (numero_comanda) VALUES (?)";
PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
ps.setString(1, "COMANDA-001");
ps.executeUpdate();

ResultSet keys = ps.getGeneratedKeys();
if (keys.next()) {
    int idGenerado = keys.getInt(1);
}
```

### P7: ¿Qué es un índice (INDEX)?
**R:** Optimiza búsquedas. Sin índice, buscar una comanda por estado requiere recorrer todas (lento). Con índice, es rápido.

```sql
CREATE INDEX idx_estado ON pedidos(estado);  -- Buscar por estado es rápido
```

### P8: ¿Qué es una transacción?
**R:** Un conjunto de operaciones que se ejecutan "todo o nada". Si una falla, se revierten todas.

```java
try {
    conexion.setAutoCommit(false);  // Desactivar auto-commit

    // Operación 1
    ps1.executeUpdate();

    // Operación 2
    ps2.executeUpdate();

    conexion.commit();  // Confirmar todo
} catch (SQLException e) {
    conexion.rollback();  // Revertir todo
}
```

### P9: ¿Qué es SQLite?
**R:** Una BD SQL **embebida** (sin servidor). Perfeccionara aplicaciones pequeñas/medianas. Los datos se guardan en un archivo (`restaurante.db`).

### P10: ¿Cómo cambio de SQLite a PostgreSQL?
**R:** Solo cambias el URL de conexión y descargasotro driver JDBC. ¡Los DAOs no cambian!

```java
// SQLite
String url = "jdbc:sqlite:restaurante.db";

// PostgreSQL
String url = "jdbc:postgresql://localhost:5432/restaurante";
```

---

## 🚀 Cómo Compilar y Ejecutar

### Paso 1: Descargar sqlite-jdbc

```bash
# Descargar desde: https://github.com/xerial/sqlite-jdbc/releases
# Ejemplo: sqlite-jdbc-3.44.0.0.jar
mkdir -p /Users/admin/Desktop/Finales/Comandas/ComandasSOL/fase5-jdbc-bd/lib
# Copiar el JAR a lib/
```

### Paso 2: Compilar

```bash
cd /Users/admin/Desktop/Finales/Comandas/ComandasSOL/fase5-jdbc-bd/src
javac -cp ".:../lib/sqlite-jdbc-3.44.0.0.jar" *.java
```

### Paso 3: Ejecutar

```bash
java -cp ".:../lib/sqlite-jdbc-3.44.0.0.jar" Main
```

---

## 📊 Comparación: Fase 4 vs Fase 5

| Aspecto | Fase 4 | Fase 5 |
|---------|--------|--------|
| **Almacenamiento** | En memoria (HashMap, ArrayList) | Base de datos (SQLite) |
| **Persistencia** | Datos se pierden al cerrar | Datos persisten |
| **Conexión** | Ninguna | JDBC a SQLite |
| **Implementación DAO** | MenuDAOMemory | MenuDAOJDBC |
| **Lenguaje** | Solo Java | Java + SQL |

---

## ✅ Checklist de Aprendizaje

- ✅ JDBC: Connection, Statement, PreparedStatement
- ✅ SQL: CREATE TABLE, INSERT, SELECT, WHERE
- ✅ ResultSet para recuperar datos
- ✅ Claves foráneas (FOREIGN KEY)
- ✅ Índices (INDEX) para optimizar
- ✅ Transacciones ACID
- ✅ SQL Injection y cómo prevenirlo
- ✅ SQLite como BD local
- ✅ Implementar DAOs con JDBC

---

## 🏆 Línea de Aprendizaje Completa

```
FASE 1: OOP Básico
   └─ Clases, ArrayList, encapsulación

FASE 2: Excepciones
   └─ Validación con try-catch, excepciones personalizadas

FASE 3: Anotaciones
   └─ Validación automática con Reflection

FASE 4: Patrón DAO
   └─ Separación lógica-persistencia, en memoria

FASE 5: JDBC y BD
   └─ Persistencia real en BD SQLite ✅
```

---

## 🎯 Ejercicios Propuestos

1. Agrega método `filtrarPlatosPorPrecio(min, max)` en MenuDAOJDBC
2. Crea reportes:
   - Platos más vendidos
   - Ingresos por día
   - Métodos de pago más usados
3. Implementa paginación en `obtenerTodos()` (LIMIT/OFFSET en SQL)
4. Agrega búsqueda de pedidos por rango de fechas

---

## 📚 Recursos de Aprendizaje

- [Oracle JDBC Tutorial (Inglés)](https://docs.oracle.com/javase/tutorial/jdbc/)
- [SQLite Official Documentation (Inglés)](https://www.sqlite.org/docs.html)
- [PreparedStatement Best Practices](https://owasp.org/www-community/attacks/SQL_Injection)

---

## 💡 Tips Importantes

1. **Siempre usa PreparedStatement**, nunca concatenes SQL
2. **Crea índices** en columnas que búsquedas frecuentes
3. **Usa transacciones** para operaciones que deben ser "todo o nada"
4. **Cierra Resources**: `rs.close()`, `ps.close()`, `conexion.close()`
5. **Valida entrada del usuario** antes de pasarla a SQL

---

**¡Felicidades! ¡Completaste las 5 fases del proyecto ComandasSOL!** 🎉

Ahora dominas:
✅ OOP Básico
✅ Excepciones
✅ Anotaciones y Reflection
✅ Patrón DAO
✅ JDBC y Bases de Datos

**Próximos pasos:** Aprende Hibernate (ORM), Spring Framework, o inténtalo con otras BD.
