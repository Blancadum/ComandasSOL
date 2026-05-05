# 🔧 CONCEPTOS TÉCNICOS Y CONFLICTOS COMUNES

## Guía para principiantes: Problemas reales que encontrarás

---

# 📌 TABLA DE CONTENIDOS

1. [Validaciones vs Excepciones](#validaciones-vs-excepciones)
2. [NullPointerException (NPE)](#nullpointerexception)
3. [Tipos de Excepciones](#tipos-de-excepciones)
4. [Try-Catch-Finally vs Try-With-Resources](#try-catch-finally-vs-try-with-resources)
5. [ArrayList vs Array](#arraylist-vs-array)
6. [Mutabilidad y Referencias](#mutabilidad-y-referencias)
7. [Memoria y Garbage Collection](#memoria-y-garbage-collection)
8. [Concurrencia](#concurrencia)
9. [Persistencia y BD](#persistencia-y-bd)
10. [Relaciones Circulares](#relaciones-circulares)
11. [Lazy Loading vs Eager Loading](#lazy-loading-vs-eager-loading)
12. [N+1 Problem](#n1-problem)
13. [Transacciones](#transacciones)

---

# 1️⃣ VALIDACIONES VS EXCEPCIONES

## 🔍 ¿Cuál es la diferencia?

### VALIDACIÓN: Comprobación

```java
// Solo VALIDA (verifica), pero NO interrumpe
if (nombre == null) {
    System.out.println("Nombre es null");
    // ↓ El código continúa ejecutándose
    nombre = "Sin nombre";
}

System.out.println("Continuamos aquí...");
```

**Resultado:** El código continúa aunque haya un problema.

---

### EXCEPCIÓN: Interrumpe ejecución

```java
// VALIDA + LANZA EXCEPCIÓN
if (nombre == null) {
    throw new NullPointerException("Nombre no puede ser null");
    // ↓ El código se DETIENE aquí
}

System.out.println("Esto NUNCA se ejecuta si nombre es null");
```

**Resultado:** La ejecución se interrumpe en ese punto.

---

## 🎯 ¿Cuándo usar cada una?

### Usa VALIDACIÓN cuando:
```java
// Caso 1: Datos opcionales
if (usuario.getApellidoOpcional() == null) {
    // Es normal que sea null, manejamos
    usuario.setApellidoOpcional("No especificado");
}

// Caso 2: Lógica normal del programa
if (saldo < monto) {
    System.out.println("Saldo insuficiente");
    return false;  // Seguimos ejecutando normalmente
}
```

### Usa EXCEPCIÓN cuando:
```java
// Caso 1: Algo que NUNCA debería pasar
if (pedido == null) {
    throw new IllegalStateException(
        "Pedido no puede ser null en este punto"
    );
}

// Caso 2: Error de programación del usuario
public Plato(String nombre, double precio) {
    if (precio < 0) {
        throw new IllegalArgumentException(
            "Precio no puede ser negativo"
        );
    }
}

// Caso 3: BD no disponible
if (connection == null) {
    throw new DatabaseException("No hay conexión a BD");
}
```

---

## 📊 Comparación

```
┌─────────────────┬──────────────┬──────────────┐
│ Aspecto         │ Validación   │ Excepción    │
├─────────────────┼──────────────┼──────────────┤
│ ¿Interrumpe?    │ No           │ Sí           │
│ ¿Se ignora?     │ Sí           │ No (fatal)   │
│ ¿Cuándo?        │ Datos normales│ Error fatal  │
│ ¿Stack trace?   │ No           │ Sí           │
│ Recuperable     │ Sí           │ Depende      │
└─────────────────┴──────────────┴──────────────┘
```

---

# 2️⃣ NullPointerException (NPE)

## 🚨 El error más frecuente en Java

### ¿Por qué ocurre?

```java
public class Restaurante {
    private ArrayList<Plato> menu;  // ← null por defecto

    public void mostrarMenu() {
        for (Plato p : menu) {  // ❌ NullPointerException aquí
            System.out.println(p);
        }
    }
}

// En Main:
Restaurante r = new Restaurante();
r.mostrarMenu();  // ❌ CRASH: menu no fue inicializado
```

**Problema:** `menu` es null porque no lo inicializamos.

---

### ✅ Solución 1: Inicializar siempre

```java
public class Restaurante {
    private ArrayList<Plato> menu = new ArrayList<>();  // ✅ Inicializa
    // O en constructor:
    public Restaurante() {
        this.menu = new ArrayList<>();  // ✅ Inicializa
    }
}
```

---

### ✅ Solución 2: Validar antes de usar

```java
public void mostrarMenu() {
    if (menu == null) {
        System.out.println("Menú no inicializado");
        return;
    }

    for (Plato p : menu) {
        System.out.println(p);
    }
}
```

---

### ✅ Solución 3: Usar Optional (Java 8+)

```java
import java.util.Optional;

public void mostrarMenu() {
    Optional.ofNullable(menu)
            .ifPresent(m -> {
                for (Plato p : m) {
                    System.out.println(p);
                }
            });
}
```

---

### 🔴 Casos comunes de NPE

```java
// 1. Campo no inicializado
ArrayList<Pedido> pedidos;  // null
pedidos.add(new Pedido());  // ❌ NPE

// 2. Retorno null no validado
Plato p = restaurante.buscarPlato(999);  // null
System.out.println(p.getNombre());  // ❌ NPE

// 3. Cadena de llamadas
restaurante.getMenu().get(0).getNombre();  // ❌ Si algo es null

// 4. Arrays
String[] nombres = null;
System.out.println(nombres[0]);  // ❌ NPE
```

---

# 3️⃣ TIPOS DE EXCEPCIONES

## 📚 Jerarquía de excepciones en Java

```
Throwable
├── Exception (Excepciones que DEBES manejar)
│   ├── CheckedException (try-catch OBLIGATORIO)
│   │   ├── IOException
│   │   ├── SQLException
│   │   └── ParseException
│   │
│   └── RuntimeException (try-catch OPCIONAL)
│       ├── NullPointerException
│       ├── IndexOutOfBoundsException
│       ├── IllegalArgumentException
│       └── ClassCastException
│
└── Error (Errores del sistema, no los manejes)
    ├── OutOfMemoryError
    ├── StackOverflowError
    └── VirtualMachineError
```

---

## 🟢 CHECKED EXCEPTIONS (Obligatorio try-catch)

```java
// Java TE OBLIGA a manejar esto
public void guardarEnArchivo() throws IOException {
    FileWriter writer = new FileWriter("archivo.txt");
    writer.write("datos");
    writer.close();
}

// En Main, DEBES hacer:
try {
    guardarEnArchivo();
} catch (IOException e) {
    System.out.println("Error al guardar: " + e.getMessage());
}

// O lanzar la excepción hacia arriba:
public static void main(String[] args) throws IOException {
    guardarEnArchivo();  // ✅ Ahora es válido
}
```

---

## 🔴 UNCHECKED EXCEPTIONS (Opcional try-catch)

```java
// Java NO TE OBLIGA, pero puede fallar en runtime
public String obtenerNombre(int indice) {
    String[] nombres = {"Juan", "María"};
    return nombres[indice];  // ❌ Si indice es 5, IndexOutOfBoundsException
}

// Puedes capturar o no:
try {
    String nombre = obtenerNombre(10);
} catch (IndexOutOfBoundsException e) {
    System.out.println("Índice fuera de rango");
}

// O simplemente:
String nombre = obtenerNombre(0);  // Si no falla, funciona
```

---

## 🎯 Excepciones comunes en tu proyecto

```java
// 1. IllegalArgumentException (entrada inválida)
if (precio < 0) {
    throw new IllegalArgumentException("Precio negativo");
}

// 2. NullPointerException (null no permitido)
if (pedido == null) {
    throw new NullPointerException("Pedido no puede ser null");
}

// 3. IllegalStateException (estado inválido)
if (estado.equals("ELIMINADO")) {
    throw new IllegalStateException("Pedido eliminado, no se puede usar");
}

// 4. SQLException (error de BD)
try {
    session.save(pedido);
} catch (SQLException e) {
    throw new DatabaseException("Error al guardar en BD", e);
}
```

---

# 4️⃣ TRY-CATCH-FINALLY VS TRY-WITH-RESOURCES

## 🔧 Método antiguo: try-catch-finally

```java
Session session = null;
try {
    session = sessionFactory.openSession();
    session.beginTransaction();

    session.save(pedido);

    session.getTransaction().commit();
    System.out.println("✅ Guardado");

} catch (Exception e) {
    if (session != null) {
        session.getTransaction().rollback();  // Deshacer si falla
    }
    System.out.println("❌ Error: " + e.getMessage());

} finally {
    if (session != null) {
        session.close();  // SIEMPRE se ejecuta
    }
}
```

**Problema:** Código repetitivo, fácil olvidar cerrar recurso.

---

## ✨ Método moderno: try-with-resources (Java 7+)

```java
try (Session session = sessionFactory.openSession()) {
    session.beginTransaction();

    session.save(pedido);

    session.getTransaction().commit();
    System.out.println("✅ Guardado");

} catch (Exception e) {
    System.out.println("❌ Error: " + e.getMessage());
}
// ✅ session.close() se llama AUTOMÁTICAMENTE
```

**Ventajas:**
- ✅ Más limpio
- ✅ No olvidamos cerrar
- ✅ Maneja rollback automático si falla

---

## 📊 Comparación

```
try-catch-finally           try-with-resources
├─ Manual close()            ├─ Auto-close()
├─ Rollback manual           ├─ Rollback automático
├─ Código largo              ├─ Código corto
└─ Fácil olvidar cerrar      └─ Imposible olvidar
```

---

# 5️⃣ ARRAYLIST VS ARRAY

## 📦 Array: Tamaño FIJO

```java
// Creas con tamaño específico
String[] nombres = new String[5];  // Espacio para 5 strings

nombres[0] = "Juan";
nombres[1] = "María";
// ... nombres[2] a nombres[4] son null

// ❌ No puedes agregar más:
nombres[5] = "Pedro";  // ❌ IndexOutOfBoundsException

// Características:
// - Tamaño fijo
// - Acceso rápido por índice: nombres[0]
// - No puedes agregar/quitar dinámicamente
```

---

## 📋 ArrayList: Tamaño DINÁMICO

```java
// Creas sin tamaño específico
ArrayList<String> nombres = new ArrayList<>();

nombres.add("Juan");
nombres.add("María");
nombres.add("Pedro");  // ✅ Crece automáticamente

// ✅ Puedes agregar sin límite:
for (int i = 0; i < 1000; i++) {
    nombres.add("Persona " + i);
}

// Características:
// - Tamaño dinámico
// - Métodos cómodos: add(), remove(), contains()
// - Lento si buscas (O(n))
// - Usa más memoria que Array
```

---

## 🎯 ¿Cuándo usar cada uno?

### Usa ARRAY cuando:
```java
// 1. Tamaño fijo y conocido
int[] numeros = new int[100];  // 100 números exactos

// 2. Rendimiento crítico
byte[] buffer = new byte[1024];  // Buffer de red

// 3. Bajo nivel (lógica de BD, JNI)
double[] matriz = new double[10][10];
```

### Usa ARRAYLIST cuando:
```java
// 1. No sabes el tamaño
ArrayList<Plato> menu = new ArrayList<>();  // Crece según lo agregues

// 2. Necesitas add/remove frecuente
ArrayList<Pedido> pedidos = new ArrayList<>();
pedidos.add(new Pedido());  // ✅ Fácil

// 3. Código de aplicación (tu caso)
private ArrayList<Plato> menu;  // ✅ Usa ArrayList
```

---

## ⚠️ Conflicto común: Modificar mientras iteras

```java
// ❌ NUNCA hagas esto:
ArrayList<Pedido> pedidos = new ArrayList<>();
pedidos.add(new Pedido(1));
pedidos.add(new Pedido(2));

for (Pedido p : pedidos) {
    if (p.getId() == 1) {
        pedidos.remove(p);  // ❌ ConcurrentModificationException
    }
}

// ✅ Solución 1: Usar Iterator
Iterator<Pedido> it = pedidos.iterator();
while (it.hasNext()) {
    Pedido p = it.next();
    if (p.getId() == 1) {
        it.remove();  // ✅ Seguro
    }
}

// ✅ Solución 2: Crear nueva lista
ArrayList<Pedido> aEliminar = new ArrayList<>();
for (Pedido p : pedidos) {
    if (p.getId() == 1) {
        aEliminar.add(p);
    }
}
pedidos.removeAll(aEliminar);
```

---

# 6️⃣ MUTABILIDAD Y REFERENCIAS

## 🔗 El problema de las referencias

```java
// Cuando pasas un objeto, pasas la REFERENCIA, no la copia
Pedido pedido1 = new Pedido(1);
pedido1.cambiarEstado("LISTO");

Pedido pedido2 = pedido1;  // ← No copia, es la misma referencia
pedido2.cambiarEstado("PAGADO");

System.out.println(pedido1.getEstado());  // PAGADO ← Cambió!
System.out.println(pedido2.getEstado());  // PAGADO
// Son el MISMO objeto
```

---

## ⚠️ Conflicto: Mutabilidad en HashMap

```java
// ❌ PROBLEMA: Si cambias un objeto en HashMap, se daña
HashMap<Integer, Pedido> pedidos = new HashMap<>();
Pedido p = new Pedido(1);
p.cambiarEstado("PENDIENTE");
pedidos.put(1, p);

// Alguien modifica el pedido
p.cambiarEstado("PAGADO");

// El HashMap está inconsistente ahora
System.out.println(pedidos.get(1).getEstado());  // PAGADO
```

---

## ✅ Soluciones

```java
// Solución 1: Hacer copias
Pedido original = new Pedido(1);
Pedido copia = new Pedido(original.getId());
// Ahora puedes modificar copia sin afectar original

// Solución 2: Usar Immutable (no cambiar después de crear)
public class PedidoInmutable {
    private final int id;
    private final String estado;

    public PedidoInmutable(int id, String estado) {
        this.id = id;
        this.estado = estado;
    }
    // Sin setters, no se puede cambiar
}

// Solución 3: Devolver copias defensivas
public Pedido obtenerPedido(int id) {
    Pedido original = pedidos.get(id);
    return new Pedido(original);  // Devuelve copia, no referencia
}
```

---

# 7️⃣ MEMORIA Y GARBAGE COLLECTION

## 💾 Cómo funciona la memoria en Java

```
Heap (montón)
├─ Objetos (Pedido, Plato, etc.)
├─ ArrayList, HashMap
└─ Datos variables

Stack (pila)
├─ Variables locales
├─ Parámetros de métodos
└─ Referencias

Cuando una variable sale de scope, la referencia se borra del Stack.
Si no hay más referencias, el Garbage Collector elimina el objeto del Heap.
```

---

## ⚠️ Memory Leak: Referencias no liberadas

```java
// ❌ MEMORY LEAK: ArrayList nunca se vacía
public class Restaurante {
    private static ArrayList<Pedido> pedidosAcumulados = new ArrayList<>();

    public void crearPedido() {
        Pedido p = new Pedido(++id);
        pedidosAcumulados.add(p);  // Se acumula siempre
        // Nunca se elimina, crece infinitamente
    }
}

// Después de 10000 pedidos:
// ❌ OutOfMemoryError: Java heap space

// ✅ SOLUCIÓN: Limpiar cuando sea necesario
public void limpiarPedidosAntiguos() {
    ArrayList<Pedido> aEliminar = new ArrayList<>();
    for (Pedido p : pedidosAcumulados) {
        if (p.getFecha().isBefore(LocalDateTime.now().minusDays(30))) {
            aEliminar.add(p);  // Más de 30 días
        }
    }
    pedidosAcumulados.removeAll(aEliminar);
}
```

---

## 🎯 Casos comunes en tu proyecto

```java
// ❌ BAD: Pedidos nunca se limpian
private ArrayList<Pedido> pedidos = new ArrayList<>();  // Crece infinitamente

// ✅ GOOD: Con límite o persistencia en BD
private PedidoDAO pedidoDAO;  // Usa BD, no acumula en RAM

// ❌ BAD: Referencias circular
public class Pedido {
    private Restaurante restaurante;  // ← Referencia de vuelta
}
public class Restaurante {
    private ArrayList<Pedido> pedidos;  // ← Referencia hacia adelante
}
// No puedes limpiar una si tienes la otra

// ✅ GOOD: Solo referencias hacia adelante
Pedido sabe de Plato, pero Plato NO sabe de Pedido
```

---

# 8️⃣ CONCURRENCIA

## 🔄 Problema: Multi-threading sin sincronización

```java
// ❌ PELIGRO: Si dos threads modifican ArrayList
public class Restaurante {
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public void agregarPedido(Pedido p) {
        // Thread 1 y Thread 2 ejecutan SIMULTÁNEAMENTE
        pedidos.add(p);  // ❌ Race condition
    }
}

// Escenario:
// Thread 1: Verifica pedidos.size() = 5
// Thread 2: Agrega pedido (size = 6)
// Thread 1: Agrega pedido, espera size = 7
// Resultado: Inconsistencia
```

---

## ✅ Solución: Sincronización

```java
// Opción 1: synchronized
public class Restaurante {
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public synchronized void agregarPedido(Pedido p) {
        // Solo un thread a la vez
        pedidos.add(p);
    }
}

// Opción 2: Collections.synchronizedList
private ArrayList<Pedido> pedidos =
    Collections.synchronizedList(new ArrayList<>());

// Opción 3: ConcurrentHashMap (mejor)
private Map<Integer, Pedido> pedidos =
    new ConcurrentHashMap<>();
```

---

## ⚠️ En tu proyecto (probablemente no necesites esto)

```java
// Si es MONOHILO (un usuario a la vez):
// ✅ No necesitas sincronización

// Si es MULTI-USUARIO (servidor web):
// ❌ Necesitas sincronización o usar Hibernate (lo maneja)

// Con Hibernate:
// ✅ Hibernate maneja la concurrencia
```

---

# 9️⃣ PERSISTENCIA Y BASE DE DATOS

## 🗄️ Conflicto: Datos en memoria vs BD

```java
// ❌ PROBLEMA: ArrayList (datos se pierden)
private ArrayList<Pedido> pedidos = new ArrayList<>();
// Cuando cierras el programa, TODO se pierde

// ✅ SOLUCIÓN: Hibernate (datos persisten)
private PedidoDAO pedidoDAO = new PedidoDAO();
// Los datos se guardan en comandas.db permanentemente
```

---

## ⚠️ Conflicto: Sincronizar ArrayList y BD

```java
// ❌ BAD: Dos fuentes de verdad
public class Restaurante {
    private ArrayList<Pedido> pedidos;  // Copia local
    private PedidoDAO dao;              // BD

    // ¿Cuál es la verdad? ¿La lista o la BD?
    // Se pueden desincronizar
}

// ✅ GOOD: Una sola fuente
public class Restaurante {
    private PedidoDAO dao;  // ← La BD es la única fuente

    public List<Pedido> getPedidos() {
        return dao.obtenerTodos();  // Siempre desde BD
    }
}
```

---

# 🔟 RELACIONES CIRCULARES

## ⚠️ Problema: Referencia mutua

```java
// ❌ PROBLEMA: Referencia circular
@Entity
public class Pedido {
    @ManyToOne
    private Restaurante restaurante;  // Pedido conoce Restaurante
}

@Entity
public class Restaurante {
    @OneToMany
    private List<Pedido> pedidos;  // Restaurante conoce Pedidos
}

// Problema en Hibernate:
// - Serialización infinita (JSON, XML)
// - Lazy loading infinito
// - Memoria infinita si cargas todo
```

---

## ✅ Solución: Un solo lado conoce al otro

```java
// ✅ BUENO: Solo Pedido conoce Restaurante
@Entity
public class Pedido {
    @ManyToOne
    private Restaurante restaurante;  // ✅ Necesario
}

@Entity
public class Restaurante {
    // ❌ NO poner List<Pedido> aquí
    // Si necesitas obtener pedidos:
    // SELECT * FROM pedidos WHERE restaurante_id = ?
}

// En Main:
Restaurante r = pedidoDAO.obtenerPedidos(restauranteId);
// En lugar de:
// List<Pedido> = restaurante.getPedidos();
```

---

## 🎯 En tu proyecto (Fase 5)

```java
// ✅ CORRECTO: DetalleItem → Plato (un solo sentido)
@Entity
public class DetalleItem {
    @ManyToOne
    private Plato plato;  // DetalleItem conoce Plato
}

// Plato NO conoce DetalleItem, ¡perfecto!
@Entity
public class Plato {
    // No tiene referencia a DetalleItem
}
```

---

# 1️⃣1️⃣ LAZY LOADING VS EAGER LOADING

## 🦥 Lazy Loading: Carga CUANDO se necesita

```java
@Entity
public class Pedido {
    @OneToMany(fetch = FetchType.LAZY)  // ← LAZY
    private List<DetalleItem> items;
}

// Comportamiento:
Pedido p = session.get(Pedido.class, 1);
// ✅ Pedido cargado
// ❌ items AÚN NO cargado (null)

System.out.println(p.getItems().size());
// ✅ AQUÍ se carga items de BD (SELECT adicional)
```

**Problema:** Si accedes después de cerrar la sesión:
```java
Pedido p = pedidoDAO.obtenerPorId(1);  // Sesión cierra aquí
System.out.println(p.getItems());  // ❌ LazyInitializationException
```

---

## 🦅 Eager Loading: Carga TODO de inmediato

```java
@Entity
public class Pedido {
    @OneToMany(fetch = FetchType.EAGER)  // ← EAGER
    private List<DetalleItem> items;
}

// Comportamiento:
Pedido p = session.get(Pedido.class, 1);
// ✅ Pedido cargado
// ✅ items TAMBIÉN cargado (SELECT con JOIN)

System.out.println(p.getItems());  // ✅ Ya está en memoria
```

---

## 🎯 ¿Cuándo usar cada uno?

```java
// LAZY: Cuando no siempre necesitas los items
@OneToMany(fetch = FetchType.LAZY)
private List<DetalleItem> items;

// EAGER: Cuando SIEMPRE necesitas los items
@OneToMany(fetch = FetchType.EAGER)
private List<DetalleItem> items;

// En tu proyecto:
// Pedido tiene DetalleItem
// SIEMPRE necesitas los items para calcular subtotal
// ✅ Usa EAGER
```

---

# 1️⃣2️⃣ N+1 PROBLEM

## ⚠️ El problema clásico

```java
// ❌ PROBLEMA: N+1 queries
List<Pedido> pedidos = session.createQuery("FROM Pedido").list();
// Query 1: SELECT * FROM pedidos (1 query)

for (Pedido p : pedidos) {
    List<DetalleItem> items = p.getItems();
    // Query 2, 3, 4, 5... (N queries más)
    // Si hay 100 pedidos: 1 + 100 = 101 queries
}
```

**Total:** 101 queries a BD (¡MUY lento!)

---

## ✅ Solución 1: EAGER loading

```java
@Entity
public class Pedido {
    @OneToMany(fetch = FetchType.EAGER)  // ← Carga todo
    private List<DetalleItem> items;
}

// Ahora:
List<Pedido> pedidos = session.createQuery("FROM Pedido").list();
// Query 1: SELECT * FROM pedidos
// Query 2: SELECT * FROM detalle_items WHERE pedido_id IN (...)
// Total: 2 queries (mucho mejor)
```

---

## ✅ Solución 2: JOIN explícito

```java
String hql = "SELECT DISTINCT p FROM Pedido p " +
             "LEFT JOIN FETCH p.items " +
             "WHERE p.id > 0";

List<Pedido> pedidos = session.createQuery(hql).list();
// Query 1: SELECT p.*, d.* FROM pedidos p
//          LEFT JOIN detalle_items d ON p.id = d.pedido_id
// Total: 1 query (óptimo)
```

---

## 🎯 En tu proyecto

```java
// Tu código actual está bien porque:
@OneToMany(fetch = FetchType.EAGER)  // ← Cargas todo de una
private List<DetalleItem> items;

// Por eso en PedidoDAO:
List<Pedido> pedidos = query.getResultList();
// Los items ya vienen cargados, sin N+1
```

---

# 1️⃣3️⃣ TRANSACCIONES

## 🔄 ¿Qué es una transacción?

Una **transacción** es un conjunto de operaciones que se ejecutan como UNA unidad:
- **Todas se hacen** o **ninguna se hace**
- No hay estados intermedios

---

## ❌ Sin transacción: Peligro

```java
// Sin transacción
Pedido p = new Pedido(1);
p.agregarItem(plato1, 2);   // Se inserta
session.save(p);

DetalleItem item = p.getItems().get(0);
item.setCantidad(10000);    // Se actualiza
session.update(item);

// Si falla aquí, el pedido tiene cantidad incorrecta
int resultado = 1 / 0;  // ❌ Error
// Inconsistencia en BD
```

---

## ✅ Con transacción: Seguro

```java
// Con transacción
try {
    session.beginTransaction();  // Inicio

    Pedido p = new Pedido(1);
    p.agregarItem(plato1, 2);
    session.save(p);

    DetalleItem item = p.getItems().get(0);
    item.setCantidad(10000);
    session.update(item);

    int resultado = 1 / 0;  // ❌ Error

    session.getTransaction().commit();  // Se ejecuta si TODO es OK

} catch (Exception e) {
    session.getTransaction().rollback();  // Deshace TODO
    System.out.println("Rollback realizado");
}
// BD está consistente (o nada cambió)
```

---

## 🎯 ACID: Propiedades de transacciones

```
A - Atomicity (Atomicidad)
    Todos o nada: o todos los cambios o ninguno

C - Consistency (Consistencia)
    La BD pasa de un estado válido a otro válido

I - Isolation (Aislamiento)
    Las transacciones no se interfieren entre sí

D - Durability (Durabilidad)
    Los cambios se guardan permanentemente
```

---

## ⚠️ Conflicto: Rollback en bucle

```java
// ❌ INEFICIENTE
for (int i = 0; i < 1000; i++) {
    try {
        session.beginTransaction();
        session.save(new Pedido(i));
        session.getTransaction().commit();
        // 1000 transacciones = 1000 flush a BD
    } catch (Exception e) {
        session.getTransaction().rollback();
    }
}

// ✅ EFICIENTE
try {
    session.beginTransaction();
    for (int i = 0; i < 1000; i++) {
        session.save(new Pedido(i));
        if (i % 100 == 0) {
            session.flush();  // Flush intermedio
        }
    }
    session.getTransaction().commit();  // 1 transacción
} catch (Exception e) {
    session.getTransaction().rollback();
}
```

---

## 🎯 En tu proyecto (PedidoDAO)

```java
// Esto es correcto:
@Override
public boolean guardarPedido(Pedido pedido) {
    Session session = null;
    try {
        session = sessionFactory.openSession();
        session.beginTransaction();        // ✅ Transacción inicia

        session.save(pedido);              // ✅ Operación

        session.getTransaction().commit(); // ✅ Confirma
        return true;

    } catch (Exception e) {
        if (session != null) {
            session.getTransaction().rollback();  // ✅ Deshace si falla
        }
        return false;
    }
}
```

---

# 📋 RESUMEN: CONFLICTOS POR FASE

## Fase 1: OOP Básico
- ✅ NullPointerException
- ✅ Mutabilidad y referencias
- ✅ ArrayList vs Array

## Fase 2: Excepciones
- ✅ Validaciones vs Excepciones
- ✅ Tipos de excepciones
- ✅ Try-catch-finally

## Fase 3: DAO
- ✅ Memory leaks (referencias acumuladas)
- ✅ Concurrencia (si multi-usuario)
- ✅ Sincronización de datos

## Fase 4: Preparar Hibernate
- ✅ Configuración (paths, dialectos)
- ✅ Anotaciones (@Entity, @ManyToOne)
- ✅ Relaciones circulares

## Fase 5: Hibernate
- ✅ Lazy vs Eager loading
- ✅ N+1 problem
- ✅ Transacciones y rollback
- ✅ Persistencia real

---

# 🎓 CHECKLIST FINAL

- [ ] Valida antes de lanzar excepciones
- [ ] Inicializa SIEMPRE los ArrayList
- [ ] Usa try-with-resources en Hibernate
- [ ] Evita referencias circulares
- [ ] No modifiques ArrayList mientras iteras
- [ ] Carga relaciones con estrategia clara (EAGER/LAZY)
- [ ] Usa transacciones para operaciones críticas
- [ ] Limpia datos antiguos de memoria
- [ ] Sincroniza si es multi-usuario
- [ ] Documenta las excepciones que puede lanzar

---

**¡Espero que este documento te ahorre horas de debugging!** 🚀
