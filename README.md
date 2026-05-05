# 📂 Navegación
  > **🏠 [Proyecto Principal](https://github.com/Blancadum/ComandasSOL)**
  >
  > - ✅ [Fase 1](https://github.com/Blancadum/ComandasSOL-fase1)
  > - ✅ [Fase 2](https://github.com/Blancadum/ComandasSOL-fase2)
  > - ✅ [Fase 3](https://github.com/Blancadum/ComandasSOL-fase3)
  > - 🔄 [Fase 4](https://github.com/Blancadum/ComandasSOL-fase4)
  > -    [Fase 5](https://github.com/Blancadum/ComandasSOL-fase5)

# 🟡 FASE 4: Patrón Data Access Object (DAO)

## 📚 Objetivo de Esta Fase

Aprender el **patrón DAO** para abstraer el acceso a datos:
- ✅ Crear interfaces DAO (IMenuDAO, IPedidoDAO)
- ✅ Implementaciones en memoria (MenuDAOMemory, PedidoDAOMemory)
- ✅ Clase Venta para registrar transacciones
- ✅ Separación de responsabilidades (lógica vs persistencia)

---

## 🎯 Problema: Mezcla de Responsabilidades

En **Fase 3**, la clase `Restaurante` gestiona TODO:

```java
// ❌ FASE 3: Restaurante hace demasiadas cosas
public class Restaurante {
    private ArrayList<Plato> menu;        // Gestiona menú
    private ArrayList<Pedido> pedidos;    // Gestiona pedidos

    public void agregarPlato(Plato p) {
        menu.add(p);  // Lógica de persistencia mezclada
    }

    public Plato buscarPlato(int id) {
        for (Plato p : menu) {  // Lógica de búsqueda mezclada
            if (p.getId() == id) return p;
        }
        return null;
    }
}
```

**Problema:**
- Restaurante se encarga de **lógica de negocio** (gestionar comandas)
- Pero también de **persistencia** (guardar en ArrayList)
- Si cambias de ArrayList a BD, ¡debes modificar Restaurante!

En **Fase 4**, usamos **DAOs** para separar responsabilidades:

```java
// ✅ FASE 4: Separación de responsabilidades
public interface IMenuDAO {
    void agregarPlato(Plato plato);
    Plato obtenerPlato(int id);
    List<Plato> obtenerTodos();
}

public class MenuDAOMemory implements IMenuDAO {
    private HashMap<Integer, Plato> menu = new HashMap<>();

    @Override
    public void agregarPlato(Plato plato) {
        menu.put(plato.getId(), plato);  // Persistencia
    }

    @Override
    public Plato obtenerPlato(int id) {
        return menu.get(id);  // Persistencia
    }
}

public class Restaurante {
    private IMenuDAO menuDAO;  // Solo lógica de negocio

    public Restaurante(IMenuDAO menuDAO) {
        this.menuDAO = menuDAO;
    }

    public Plato buscarPlato(int id) {
        return menuDAO.obtenerPlato(id);  // Delega al DAO
    }
}
```

---

## 🏗️ Arquitectura del Patrón DAO

```
┌─────────────────────────────────┐
│      Main.java                  │
│  (Crear restaurante + DAOs)     │
└────────────────┬────────────────┘
                 │
    ┌────────────▼────────────┐
    │   Restaurante.java      │
    │   (Lógica de negocio)   │
    └────────────┬────────────┘
                 │
     ┌───────────▼───────────┐
     │  IMenuDAO (Interfaz)  │
     │  IPedidoDAO (Interfaz)│
     └───────────┬───────────┘
                 │
    ┌────────────┴────────────┐
    │                         │
┌───▼─────────────┐  ┌───────▼──────────┐
│ MenuDAOMemory   │  │ PedidoDAOMemory  │
│ (Implementación)│  │ (Implementación) │
└─────────────────┘  └──────────────────┘
   HashMap<Plato>      ArrayList<Pedido>
```

---

## 🔌 Interfaces DAO

### 1. **IMenuDAO**

```java
import java.util.List;

public interface IMenuDAO {
    // Operaciones CRUD
    void agregarPlato(Plato plato);
    Plato obtenerPlato(int id);
    List<Plato> obtenerTodos();
    List<Plato> obtenerPorCategoria(String categoria);
    void actualizarPlato(Plato plato);
    void eliminarPlato(int id);
}
```

---

### 2. **IPedidoDAO**

```java
import java.util.List;

public interface IPedidoDAO {
    // Operaciones CRUD
    void crearPedido(Pedido pedido);
    Pedido obtenerPedido(int id);
    List<Pedido> obtenerTodos();
    List<Pedido> obtenerPorEstado(String estado);
    void actualizarEstado(int idPedido, String nuevoEstado);
    void eliminarPedido(int id);

    // Operaciones de venta
    void registrarVenta(Venta venta);
    List<Venta> obtenerVentasPorFecha(LocalDate fecha);
}
```

---

## 📦 Clase Venta

Registra una **transacción completada**:

```java
import java.time.LocalDateTime;

public class Venta {
    private int id;
    private int idPedido;      // FK a Pedido
    private double totalPagado;
    private String metodoPago; // "efectivo", "tarjeta"
    private LocalDateTime horaCompletado;

    // Constructor
    public Venta(int id, int idPedido, double totalPagado, String metodoPago) {
        this.id = id;
        this.idPedido = idPedido;
        this.totalPagado = totalPagado;
        this.metodoPago = metodoPago;
        this.horaCompletado = LocalDateTime.now();
    }

    // Getters
    public int getId() { return id; }
    public int getIdPedido() { return idPedido; }
    public double getTotalPagado() { return totalPagado; }
    public String getMetodoPago() { return metodoPago; }
    public LocalDateTime getHoraCompletado() { return horaCompletado; }

    @Override
    public String toString() {
        return String.format("Venta #%d | Pedido: %d | Total: %.2f€ | %s | %s",
            id, idPedido, totalPagado, metodoPago, horaCompletado);
    }
}
```

---

## 💾 Implementación en Memoria

### MenuDAOMemory

```java
import java.util.*;

public class MenuDAOMemory implements IMenuDAO {
    private HashMap<Integer, Plato> menu;

    public MenuDAOMemory() {
        this.menu = new HashMap<>();
    }

    @Override
    public void agregarPlato(Plato plato) {
        menu.put(plato.getId(), plato);
    }

    @Override
    public Plato obtenerPlato(int id) {
        return menu.get(id);
    }

    @Override
    public List<Plato> obtenerTodos() {
        return new ArrayList<>(menu.values());
    }

    @Override
    public List<Plato> obtenerPorCategoria(String categoria) {
        List<Plato> resultado = new ArrayList<>();
        for (Plato p : menu.values()) {
            if (p.getCategoria().equals(categoria)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    @Override
    public void actualizarPlato(Plato plato) {
        menu.put(plato.getId(), plato);
    }

    @Override
    public void eliminarPlato(int id) {
        menu.remove(id);
    }
}
```

### PedidoDAOMemory

```java
import java.util.*;

public class PedidoDAOMemory implements IPedidoDAO {
    private ArrayList<Pedido> pedidos;
    private ArrayList<Venta> ventas;

    public PedidoDAOMemory() {
        this.pedidos = new ArrayList<>();
        this.ventas = new ArrayList<>();
    }

    @Override
    public void crearPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    @Override
    public Pedido obtenerPedido(int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public List<Pedido> obtenerTodos() {
        return new ArrayList<>(pedidos);
    }

    @Override
    public List<Pedido> obtenerPorEstado(String estado) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (p.getEstado().equals(estado.toUpperCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    @Override
    public void actualizarEstado(int idPedido, String nuevoEstado) {
        Pedido p = obtenerPedido(idPedido);
        if (p != null) {
            p.cambiarEstado(nuevoEstado);
        }
    }

    @Override
    public void eliminarPedido(int id) {
        pedidos.removeIf(p -> p.getId() == id);
    }

    @Override
    public void registrarVenta(Venta venta) {
        ventas.add(venta);
    }

    @Override
    public List<Venta> obtenerVentasPorFecha(LocalDate fecha) {
        List<Venta> resultado = new ArrayList<>();
        for (Venta v : ventas) {
            if (v.getHoraCompletado().toLocalDate().equals(fecha)) {
                resultado.add(v);
            }
        }
        return resultado;
    }
}
```

---

## 🎯 Cómo usar los DAOs

```java
public class Main {
    public static void main(String[] args) {
        // 1. Crear los DAOs
        IMenuDAO menuDAO = new MenuDAOMemory();
        IPedidoDAO pedidoDAO = new PedidoDAOMemory();

        // 2. Crear restaurante con los DAOs
        Restaurante restaurante = new Restaurante(menuDAO, pedidoDAO);
        restaurante.inicializarMenu();

        // 3. Usar el restaurante
        Plato p = restaurante.buscarPlato(1);  // DAO gestiona la búsqueda
        Pedido comanda = restaurante.crearComanda();
        comanda.agregarItem(p, 2);
        restaurante.registrarPedido(comanda);  // DAO guarda el pedido

        // 4. Consultar desde los DAOs
        List<Pedido> activos = restaurante.obtenerPorEstado("PENDIENTE");
        for (Pedido ped : activos) {
            System.out.println(ped);
        }
    }
}
```

---

## ❓ Preguntas y Respuestas

### P1: ¿Qué es el patrón DAO?
**R:** Es un patrón que **separa la lógica de negocio del acceso a datos**. Los DAOs manejan toda la persistencia (guardar, buscar, actualizar) para que el resto del código no se preocupe por dónde se guardan los datos.

### P2: ¿Por qué usar interfaces (IMenuDAO) en lugar de clases directas?
**R:** Las interfaces permiten **múltiples implementaciones**. Hoy usas HashMap, mañana cambias a BD sin tocar Restaurante.

### P3: ¿Qué es una implementación "en memoria"?
**R:** Guardar los datos en **objetos de Java** (ArrayList, HashMap) durante la ejecución. Cuando cierras el programa, los datos se pierden.

### P4: ¿Cuál es la diferencia entre HashMap y ArrayList para DAOs?
**R:**
- **HashMap**: Búsqueda rápida por ID (O(1))
- **ArrayList**: Mejor para listas ordenadas

### P5: ¿Cómo puedo cambiar de HashMap a BD en Fase 5?
**R:** Crearás `MenuDAOJDBC` que implemente `IMenuDAO` pero usando SQL. **Restaurante no cambia nada**.

### P6: ¿Qué es la inyección de dependencias?
**R:** Pasar las dependencias (DAOs) al constructor en lugar de crearlas dentro:
```java
// ❌ Sin inyección
Restaurante r = new Restaurante();
r.menuDAO = new MenuDAOMemory();  // Acoplado

// ✅ Con inyección
Restaurante r = new Restaurante(new MenuDAOMemory());  // Flexible
```

### P7: ¿Cuándo registro una Venta?
**R:** Cuando un cliente **paga** su comanda. Se registra cuánto pagó, cómo (efectivo/tarjeta) y cuándo.

### P8: ¿Puedo tener múltiples implementaciones del mismo DAO?
**R:** Sí, eso es el objetivo del patrón:
- `MenuDAOMemory`: En memoria
- `MenuDAOJDBC`: Con BD
- `MenuDAOMock`: Para testing

### P9: ¿Qué métodos debe tener un DAO?
**R:** Depende de las operaciones necesarias. Típicamente: CREATE, READ, UPDATE, DELETE (CRUD).

### P10: ¿Es obligatorio usar Reflection en Fase 4?
**R:** No, usas las excepciones y validaciones de Fase 2 (aún heredadas en Fase 3).

---

## 🚀 Cómo Compilar y Ejecutar

```bash
cd /Users/admin/Desktop/Finales/Comandas/ComandasSOL/fase4-patron-dao/src
javac *.java
java Main
```

---

## 📊 Comparación: Fase 3 vs Fase 4

| Aspecto | Fase 3 | Fase 4 |
|---------|--------|--------|
| **Almacenamiento** | ArrayList/HashMap en Restaurante | ArrayList/HashMap en DAO |
| **Responsabilidad** | Restaurante: lógica + persistencia | Restaurante: lógica, DAO: persistencia |
| **Cambiar BD** | Modifica Restaurante | Crea nueva clase DAO |
| **Testing** | Difícil sin BD real | Fácil con DAO mock |

---

## ✅ Checklist de Aprendizaje

- ✅ Qué es el patrón DAO y por qué usarlo
- ✅ Crear interfaces DAO (IMenuDAO, IPedidoDAO)
- ✅ Implementar DAOs en memoria
- ✅ Usar HashMap y ArrayList en DAOs
- ✅ Inyección de dependencias
- ✅ Clase Venta para transacciones
- ✅ Separación de responsabilidades

---

## 🔗 Conexión con Fase 5

En **Fase 5 - JDBC**, aprenderemos:
- **Conexiones a BD** con JDBC
- **Implementaciones DAO en SQL** (MenuDAOJDBC, PedidoDAOJDBC)
- **Persistencia real** en lugar de memoria

---

## 🎯 Ejercicios Propuestos

1. Crea `CategoriaDAOMemory` para gestionar categorías
2. Agrega método `obtenerVentasTotales()` a PedidoDAO
3. Implementa método `filtrarPlatosPorPrecio(min, max)` en MenuDAO
4. Crea `PedidoDAOMock` para testing sin BD

---

**¡Listo para pasar a Fase 5? ¡Aprenderemos JDBC y BD reales!** 🚀
