# 🤔 PREGUNTAS Y RESPUESTAS: Mejora tu Razonamiento Lógico

## Desarrolla pensamiento crítico en Java y Programación

---

# 📚 CÓMO USAR ESTE DOCUMENTO

1. **Lee la pregunta**
2. **Intenta responder SIN ver la respuesta**
3. **Compara con la respuesta proporcionada**
4. **Lee la explicación profunda**
5. **Piensa: ¿Cuándo aplicaría esto en mi proyecto?**

---

# 🎯 NIVEL 1: CONCEPTOS FUNDAMENTALES

## P1: ¿Cuál es la diferencia entre una clase y un objeto?

<details>
<summary>Respuesta Corta</summary>

**Clase:** Plano/Plantilla (Qué cosas son)
**Objeto:** Instancia real (Qué cosas específicas tienes)

</details>

### Explicación Profunda

```
Clase Plato:              Objetos Plato:
┌─────────────┐          ┌─────────────┐
│ id          │          │ id: 1       │  Objeto 1
│ nombre      │    →     │ nombre: "..." │
│ precio      │          │ precio: 10.0 │
└─────────────┘          └─────────────┘
 (Plantilla)
                          ┌─────────────┐
                          │ id: 2       │  Objeto 2
                          │ nombre: "..." │
                          │ precio: 8.50 │
                          └─────────────┘
```

**Analogía:** Una receta (clase) vs 100 pizzas diferentes (objetos)

### ¿Cuándo importa en tu proyecto?

```java
// ❌ Confusión: Pensar que Plato es un plato específico
Plato p = ...;  // Parece específico

// ✅ Realidad: Plato es la definición
// La instancia específica es el objeto
Plato p = new Plato(1, "Pizza", "Principales", 12.0);
// Ahora p es UN objeto específico
```

---

## P2: ¿Por qué usamos `private` en lugar de `public`?

<details>
<summary>Respuesta Corta</summary>

Porque necesitamos **controlar** cómo se modifican los datos.

</details>

### Explicación Profunda

```java
// ❌ SIN encapsulación (public)
public class Plato {
    public double precio;  // Cualquiera puede cambiar
}

Plato p = new Plato();
p.precio = -1000;  // ❌ ¡Precio negativo!
p.precio = Double.POSITIVE_INFINITY;  // ❌ ¡Precio infinito!

// ✅ CON encapsulación (private)
public class Plato {
    private double precio;

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("No válido");
        }
        this.precio = precio;  // ✅ Solo números válidos
    }
}
```

**Análisis de impacto:**

| Aspecto | public | private |
|---------|--------|---------|
| Control | ❌ Ninguno | ✅ Total |
| Flexibilidad | ❌ Rígido | ✅ Flexible |
| Bugs | ❌ Muchos | ✅ Pocos |
| Mantenibilidad | ❌ Difícil | ✅ Fácil |

### ¿Cuándo importa?

Imagina 10 restaurantes usando tu clase `Plato`:

```
Si cambias la lógica interna:
- public → ❌ Todos los restaurantes se rompen
- private → ✅ Cambias solo tu código
```

---

## P3: ¿Qué pasa si no inicializas un ArrayList?

<details>
<summary>Respuesta Corta</summary>

**NullPointerException** cuando intentes usarlo.

</details>

### Explicación Profunda

```java
// ❌ NO inicializas
public class Restaurante {
    private ArrayList<Plato> menu;  // null por defecto
}

// En main:
Restaurante r = new Restaurante();
r.mostrarMenu();  // ❌ NPE en el for loop

// ✅ SÍ inicializas
public class Restaurante {
    private ArrayList<Plato> menu = new ArrayList<>();  // Inicializado
}

// En main:
Restaurante r = new Restaurante();
r.mostrarMenu();  // ✅ Funciona, lista vacía
```

### Análisis de Consecuencias

```
No inicializar:
├─ Fácil de olvidar
├─ Error aparece en runtime (no en compilación)
├─ Stack trace confuso
└─ Causa crashes

Inicializar siempre:
├─ Código más seguro
├─ Comportamiento predecible
├─ Fácil mantener
└─ Menos bugs
```

### Regla de Oro

```
Toda variable que es objeto DEBE inicializarse:

ArrayList list = new ArrayList();  ✅
String s = "";                     ✅
Date d = null;                     ❌ (a menos que sea intencional)
```

---

# 🎯 NIVEL 2: LÓGICA Y FLUJO

## P4: ¿Cuál es la diferencia entre `==` y `.equals()`?

<details>
<summary>Respuesta Corta</summary>

- `==` Compara **referencias** (mismo objeto en memoria)
- `.equals()` Compara **contenido** (mismos valores)

</details>

### Explicación Profunda

```java
// Ejemplo con String
String s1 = new String("Hola");
String s2 = new String("Hola");
String s3 = s1;

// ¿Son iguales?
s1 == s2           // ❌ false (referencias diferentes)
s1.equals(s2)      // ✅ true (contenido igual)

s1 == s3           // ✅ true (misma referencia)
s1.equals(s3)      // ✅ true (contenido igual)

// Visualización:
Memory Layout:
┌──────────┐  s1 ──┐
│ "Hola"   │       │
└──────────┘       ├─ Diferentes objetos
┌──────────┐  s2 ──┤
│ "Hola"   │       │
└──────────┘       └─ Mismo contenido
┌──────────┐
│ "Hola"   │  s1, s3 ← Misma referencia
└──────────┘
```

### Ejemplo en tu proyecto

```java
// ❌ INCORRECTO: Comparar estados con ==
Pedido p = obtenerPedido(1);
if (p.getEstado() == "PAGADO") {  // ❌ Puede fallar
    // No garantizado
}

// ✅ CORRECTO: Comparar con .equals()
if (p.getEstado().equals("PAGADO")) {  // ✅ Seguro
    // Siempre funciona
}
```

### Regla

```
Objetos complejos (String, Pedido, etc.):
- Usa .equals()

Primitivos (int, boolean, double):
- Usa ==

Null check:
- if (objeto == null)  ✅ Ok (null es referencia especial)
```

---

## P5: ¿Qué ocurre si modificas un objeto dentro de un ArrayList?

<details>
<summary>Respuesta Corta</summary>

El ArrayList contendrá el objeto **modificado**, porque guarda **referencias**, no copias.

</details>

### Explicación Profunda

```java
ArrayList<Pedido> pedidos = new ArrayList<>();

Pedido p = new Pedido(1);
p.cambiarEstado("PENDIENTE");
pedidos.add(p);  // Agrega REFERENCIA, no copia

// Ahora modificas el objeto:
p.cambiarEstado("PAGADO");

// ¿Qué está en el ArrayList?
Pedido pEnLista = pedidos.get(0);
System.out.println(pEnLista.getEstado());  // PAGADO ← Cambió!

// Visualización:
pedidos = [referencia ──┐
                       │
                       ▼
                   ┌──────────┐
                   │ Pedido   │
                   │ estado: "PAGADO"
                   └──────────┘
                       ▲
                       │
                   p ──┘ (Mismo objeto)
```

### ¿Es esto un problema?

**Depende del contexto:**

```java
// ✅ INTENCIONAL: Quieres que se actualice
ArrayList<Pedido> pedidos = new ArrayList<>();
Pedido p = new Pedido(1);
pedidos.add(p);

p.cambiarEstado("PAGADO");
// Ahora pedidos.get(0) también está PAGADO ✅

// ❌ ACCIDENTAL: No querías que cambie
ArrayList<Pedido> backup = new ArrayList<>();
Pedido p = new Pedido(1);
backup.add(p);  // Guardas respaldo

p.cambiarEstado("ELIMINADO");
// ¡El "respaldo" también cambió! ❌

// ✅ SOLUCIÓN: Copia defensiva
Pedido copia = new Pedido(p.getId());
backup.add(copia);  // Ahora son independientes
```

---

## P6: ¿Cómo evitas cambios accidentales a un ArrayList?

<details>
<summary>Respuesta Corta</summary>

Devuelve **copias** en lugar de referencias directas.

</details>

### Explicación Profunda

```java
// ❌ MAL: Expones la lista interna
public ArrayList<Pedido> getPedidos() {
    return pedidos;  // ¡Cualquiera puede modificarla!
}

// En Main:
ArrayList<Pedido> lista = restaurante.getPedidos();
lista.clear();  // ❌ ¡Se limpió la lista interna!

// ✅ BIEN: Devuelves una copia
public ArrayList<Pedido> getPedidos() {
    return new ArrayList<>(pedidos);  // Copia segura
}

// En Main:
ArrayList<Pedido> lista = restaurante.getPedidos();
lista.clear();  // ✅ Solo la copia se limpió
restaurante.getPedidos();  // Original intacta
```

### Impacto de seguridad

```
Sin protección:
┌──────────────┐
│ Restaurante  │
│ pedidos ────┐│  Cualquiera accede
│             ││
└──────────────┘│
                ▼
          ┌─────────────┐
          │ [P1, P2, P3]│ ← Puede modificar
          └─────────────┘

Con protección (copia):
┌──────────────┐
│ Restaurante  │
│ pedidos ────┐│  Internos protegidos
│             ││
└──────────────┘│
                ▼ Copia devuelta
          ┌─────────────┐
          │ [P1, P2, P3]│ ← Copia segura
          └─────────────┘
```

---

# 🎯 NIVEL 3: DEBUGGING Y ANÁLISIS

## P7: Tienes este error. ¿Cuál es la causa raíz?

```
Exception in thread "main" java.lang.NullPointerException
    at Restaurante.mostrarMenu(Restaurante.java:52)
    at Main.main(Main.java:15)
```

<details>
<summary>Respuesta Corta</summary>

Algo en línea 52 de Restaurante.java es **null** y estás intentando usar.

</details>

### Explicación Profunda

```java
// Restaurante.java línea 52
public void mostrarMenu() {
    for (Plato p : menu) {  // ❌ menu es null
        System.out.println(p.getInfo());
    }
}

// Causas posibles:
// 1. menu nunca se inicializó
private ArrayList<Plato> menu;  // ❌ null por defecto

// 2. Se asignó null accidentalmente
public void resetearMenu() {
    menu = null;  // ❌ Alguien hizo esto
}

// 3. Constructor no se ejecutó
Restaurante r = new Restaurante();
// Si el constructor no inicializa menu...

// ¿Cómo debuggear?
public void mostrarMenu() {
    System.out.println("DEBUG: menu = " + menu);  // ← Ver qué es

    if (menu == null) {
        System.out.println("ERROR: menu no inicializado");
        return;
    }

    for (Plato p : menu) {
        System.out.println(p.getInfo());
    }
}
```

### Técnica de debugging

```java
// 1. Agrega prints antes de la línea que falla
System.out.println("DEBUG: menu = " + menu);
System.out.println("DEBUG: menu.size() = " + menu.size());

// 2. Verifica supuestos
if (menu == null) {
    System.out.println("Menu es null!");
    return;
}

// 3. Mira el stack trace de abajo hacia arriba
// main() → mostrarMenu() → Error
//                        ▲ Empieza aquí
```

---

## P8: Este código falla. ¿Por qué?

```java
ArrayList<Pedido> pedidos = new ArrayList<>();

for (Pedido p : pedidos) {
    if (p.getId() == 1) {
        pedidos.remove(p);  // ❌ Falla aquí
    }
}
```

<details>
<summary>Respuesta Corta</summary>

**ConcurrentModificationException**: No puedes modificar un ArrayList mientras lo iteras.

</details>

### Explicación Profunda

```
¿Qué pasa en memoria?

for (Pedido p : pedidos)  ← Iterator comienza
     │
     ▼
Iterator apunta a índice 0
Estructura interna: [P1, P2, P3, P4]
                     ▲
                     Aquí estamos

Luego:
pedidos.remove(p)  ← Modificas ArrayList
Estructura ahora: [P1, P3, P4]  ← Índices cambiaron
                     ▲
                     Iterator ¿confundido?

Iterator.next() ← ❌ Falla porque estructura cambió
```

### Soluciones

```java
// Solución 1: Iterator explícito
Iterator<Pedido> it = pedidos.iterator();
while (it.hasNext()) {
    Pedido p = it.next();
    if (p.getId() == 1) {
        it.remove();  // ✅ Safe remove via iterator
    }
}

// Solución 2: Crear lista de eliminación
ArrayList<Pedido> aEliminar = new ArrayList<>();
for (Pedido p : pedidos) {
    if (p.getId() == 1) {
        aEliminar.add(p);
    }
}
pedidos.removeAll(aEliminar);  // ✅ Modificas después

// Solución 3: Stream (Java 8+)
pedidos.removeIf(p -> p.getId() == 1);  // ✅ Limpio
```

### En tu proyecto

```java
// ❌ Posible en PedidoDAO
public List<Pedido> obtenerPorEstado(String estado) {
    ArrayList<Pedido> resultado = new ArrayList<>(pedidos);

    for (Pedido p : resultado) {
        if (!p.getEstado().equals(estado)) {
            resultado.remove(p);  // ❌ Peligro
        }
    }
    return resultado;
}

// ✅ MEJOR
public List<Pedido> obtenerPorEstado(String estado) {
    ArrayList<Pedido> resultado = new ArrayList<>();
    for (Pedido p : pedidos) {
        if (p.getEstado().equals(estado)) {
            resultado.add(p);  // Agregar, no eliminar
        }
    }
    return resultado;
}
```

---

# 🎯 NIVEL 4: ARQUITECTURA Y DISEÑO

## P9: ¿Por qué separamos lógica (Restaurante) de datos (PedidoDAO)?

<details>
<summary>Respuesta Corta</summary>

Porque cada una cambia por razones diferentes, así son **independientes**.

</details>

### Explicación Profunda

**Cambios esperados:**

```
Lógica de negocio cambia cuando:
├─ El dueño quiere nuevo menú
├─ Quiere cambiar descuentos
└─ Quiere nueva política de pedidos

Acceso a datos cambia cuando:
├─ Cambias de ArrayList a BD
├─ Cambias de SQLite a MySQL
└─ Cambias de Hibernate a JPA
```

### Sin separación (Acoplado)

```java
// ❌ MAL: Todo mezclado
public class Restaurante {
    private ArrayList<Pedido> pedidos;

    public void mostrarEstadísticas() {
        double total = 0;
        for (Pedido p : pedidos) {  // ← Lógica BD aquí
            // Cálculo
        }
    }
}

// Problema: Si cambias a BD
// Tienes que reescribir TODO
```

### Con separación (Desacoplado)

```java
// ✅ BIEN: Cada uno su responsabilidad
public class Restaurante {
    private PedidoDAO dao;

    public void mostrarEstadísticas() {
        List<Pedido> pedidos = dao.obtenerTodos();  // ← DAO lo trae
        double total = 0;
        for (Pedido p : pedidos) {
            // Cálculo (no cambia)
        }
    }
}

// Ventaja: Cambiar ArrayList a BD solo afecta PedidoDAO
// Restaurante no se toca
```

### Diagrama de cambios

```
❌ Acoplado:
Cambio en BD → Afecta Restaurante → Reescribir lógica

✅ Desacoplado:
Cambio en BD → Afecta solo PedidoDAO → Restaurante intacta
```

---

## P10: ¿Cuándo usas ArrayList y cuándo usas HashMap?

<details>
<summary>Respuesta Corta</summary>

- **ArrayList**: Cuando necesitas **orden** o **recorrer**
- **HashMap**: Cuando necesitas **buscar rápido por clave**

</details>

### Explicación Profunda

```java
// ArrayList: Búsqueda O(n)
ArrayList<Plato> menu = new ArrayList<>();
menu.add(new Plato(1, "Pizza", ...));
menu.add(new Plato(2, "Pasta", ...));

Plato p = null;
for (Plato plato : menu) {
    if (plato.getId() == 1) {
        p = plato;
        break;
    }
}
// Peor caso: Revisar todos los elementos

// HashMap: Búsqueda O(1)
HashMap<Integer, Plato> menuMap = new HashMap<>();
menuMap.put(1, new Plato(1, "Pizza", ...));
menuMap.put(2, new Plato(2, "Pasta", ...));

Plato p = menuMap.get(1);  // Instantáneo
// Mejor caso: Acceso directo
```

### Comparación

| Aspecto | ArrayList | HashMap |
|---------|-----------|---------|
| Búsqueda | O(n) lento | O(1) rápido |
| Orden | ✅ Mantiene | ❌ Sin orden |
| Iterar | ✅ Natural | ⚠️ Incómodo |
| Memoria | Menos | Más |

### En tu proyecto

```java
// ✅ BIEN: MenuItem con HashMap
private HashMap<Integer, Plato> menu = new HashMap<>();

public Plato buscarPlato(int id) {
    return menu.get(id);  // O(1), rápido
}

// ✅ BIEN: Pedidos en ArrayList
private ArrayList<Pedido> pedidos = new ArrayList<>();

public List<Pedido> obtenerTodos() {
    return new ArrayList<>(pedidos);  // Orden importa
}
```

---

# 🎯 NIVEL 5: TRADE-OFFS (VENTAJAS VS DESVENTAJAS)

## P11: ¿Es mejor Lazy Loading o Eager Loading en Hibernate?

<details>
<summary>Respuesta Corta</summary>

Depende del caso:
- **Lazy**: Menos memoria, riesgo de N+1
- **Eager**: Más memoria, pero todo cargado

</details>

### Análisis detallado

```java
// LAZY LOADING: Carga cuando se necesita
@OneToMany(fetch = FetchType.LAZY)
private List<DetalleItem> items;

// Consumo:
Pedido p = session.get(Pedido.class, 1);  // Query 1: Solo Pedido
System.out.println(p.getItems().size());   // Query 2: Items (cuando accedo)

// Ventajas:
✅ Usa menos memoria (solo lo que necesitas)
✅ Rápido si no accedes a items

// Desventajas:
❌ N+1 problem si accedes a items de muchos pedidos
❌ LazyInitializationException si accedes después de cerrar sesión
```

```java
// EAGER LOADING: Carga todo de una
@OneToMany(fetch = FetchType.EAGER)
private List<DetalleItem> items;

// Consumo:
Pedido p = session.get(Pedido.class, 1);  // Query 1: Pedido + Items (JOIN)
System.out.println(p.getItems().size());   // Sin query adicional ✅

// Ventajas:
✅ Sin N+1 problem
✅ Todo está listo, sin sorpresas

// Desventajas:
❌ Usa más memoria
❌ Lento si no necesitas los items
```

### Decisión en tu proyecto

```
¿SIEMPRE necesitas los items de un Pedido?
    SÍ → EAGER (calcularSubtotal() los necesita)

¿A veces necesitas items, a veces no?
    → LAZY (pero cuidado con N+1)

¿Accedo después de cerrar sesión?
    → EAGER (obligatorio)
```

---

## P12: ¿ArrayList en memoria o DAO con BD?

<details>
<summary>Respuesta Corta</summary>

**Depende de:**
- Cantidad de datos
- Si necesitas persistencia
- Performance requerida

</details>

### Análisis de trade-off

```
┌─────────────────────────────────────┐
│ ArrayList en memoria                │
├─────────────────────────────────────┤
│ ✅ Ventajas:                         │
│   - Muy rápido (RAM)                │
│   - Fácil de implementar            │
│   - Bajo overhead                   │
│                                      │
│ ❌ Desventajas:                      │
│   - Datos se pierden al cerrar      │
│   - Limitado por RAM disponible     │
│   - No escalable                    │
│   - Sin seguridad/backup            │
└─────────────────────────────────────┘

┌─────────────────────────────────────┐
│ DAO con Base de Datos               │
├─────────────────────────────────────┤
│ ✅ Ventajas:                         │
│   - Datos persisten                 │
│   - Escalable (TB de datos)         │
│   - Backup/seguridad                │
│   - Multi-usuario                   │
│   - Queries complejas               │
│                                      │
│ ❌ Desventajas:                      │
│   - Más lento (disco vs RAM)        │
│   - Más complejo de implementar     │
│   - Overhead de conexión            │
│   - Transacciones necesarias        │
└─────────────────────────────────────┘
```

### Cuándo usar cada uno

```java
// Usa ArrayList cuando:
if (datosTemporales && usuario == 1) {
    // Calculadora simple
    // Aplicación de escritorio
    // Datos que no importan
    ArrayList<Data> data = new ArrayList<>();
}

// Usa DAO + BD cuando:
if (aplicacionProduccion || multiUsuario || volumenGrande) {
    // Sistema real
    // Múltiples usuarios
    // Datos que importan
    PedidoDAO dao = new PedidoDAO();
}
```

---

# 🎯 NIVEL 6: PENSAMIENTO CRÍTICO

## P13: ¿Cuál es el mejor diseño? Analiza estos dos:

### Opción A: Restaurante con todo

```java
public class Restaurante {
    private ArrayList<Plato> menu;
    private ArrayList<Pedido> pedidos;

    public void agregarPedido(Pedido p) {
        pedidos.add(p);
    }

    public Pedido obtenerPedido(int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}
```

### Opción B: Restaurante con DAO

```java
public class Restaurante {
    private ArrayList<Plato> menu;
    private PedidoDAO dao;

    public void agregarPedido(Pedido p) {
        dao.guardarPedido(p);
    }

    public Pedido obtenerPedido(int id) {
        return dao.obtenerPorId(id);
    }
}
```

<details>
<summary>Análisis</summary>

**Opción A - Problemas:**
- ❌ Restaurante tiene 2 responsabilidades
- ❌ Código duplicado (buscar por ID)
- ❌ No escalable (si hay 10000 pedidos)
- ❌ Difícil cambiar a BD después

**Opción B - Ventajas:**
- ✅ Cada clase una responsabilidad
- ✅ Fácil de probar (MockDAO)
- ✅ Escalable (DAO lo maneja)
- ✅ Fácil cambiar a BD (solo PedidoDAO)

**Veredicto: B es superior**

Pero depende del contexto:
- Si es tarea pequeña → A es ok
- Si es proyecto real → B es necesario

</details>

---

## P14: ¿Qué pasa si no validamos entrada de usuario?

<details>
<summary>Respuesta Corta</summary>

**El programa falla de manera impredecible.**

</details>

### Análisis de riesgos

```java
// Sin validación
public void crearPedido() {
    System.out.print("ID del plato: ");
    int idPlato = scanner.nextInt();  // Usuario escribe "abc"
    // ❌ InputMismatchException

    Plato p = buscarPlato(idPlato);
    if (p != null) {
        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();  // Usuario escribe "-5"
        // ❌ Cantidad negativa, error de negocio
    }
}

// Con validación
public void crearPedido() {
    System.out.print("ID del plato: ");
    try {
        int idPlato = scanner.nextInt();

        Plato p = buscarPlato(idPlato);
        if (p == null) {
            System.out.println("Plato no existe");
            return;
        }

        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();
        if (cantidad <= 0) {
            System.out.println("Cantidad debe ser positiva");
            return;
        }

        p.agregarItem(p, cantidad);
        // ✅ Continúa solo si válido

    } catch (InputMismatchException e) {
        System.out.println("Ingresa un número válido");
    }
}
```

### Cascada de problemas

```
Sin validación:
Usuario escribe basura
    ↓
InputMismatchException
    ↓
Programa crashea
    ↓
Datos inconsistentes
    ↓
Frustración del usuario

Con validación:
Usuario escribe basura
    ↓
Se detecta el error
    ↓
Mensaje claro al usuario
    ↓
Usuario reintenta
    ↓
Datos consistentes
    ↓
Usuario feliz
```

---

## P15: ¿Por qué Hibernate es mejor que ArrayList?

<details>
<summary>Respuesta Corta</summary>

Porque Hibernate **automatiza** lo que ArrayList **requiere código manual**.

</details>

### Comparación lado a lado

```java
// ArrayList: Manual todo
public void guardarPedido(Pedido p) {
    // 1. Validar
    if (p == null) throw new Exception();

    // 2. Agregar a lista
    pedidos.add(p);  // En memoria

    // 3. Guardar en archivo (tú escribes)
    ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("pedidos.dat"));
    oos.writeObject(pedidos);
    oos.close();

    // 4. Manejo de errores
    // 5. Sincronización
    // 6. Transacciones
    // ← Mucho código
}

// Hibernate: Automático
@Override
public boolean guardarPedido(Pedido pedido) {
    Session session = sessionFactory.openSession();
    try {
        session.beginTransaction();
        session.save(pedido);  // ← Una línea, todo automatizado
        session.getTransaction().commit();
        return true;
    } catch (Exception e) {
        session.getTransaction().rollback();
        return false;
    }
}
```

### Qué Hibernate automatiza

```
ArrayList (manual)                 Hibernate (automático)
├─ Serialización                   ├─ Mapeo O/R
├─ Archivo I/O                     ├─ SQL generation
├─ Concurrencia                    ├─ Transacciones
├─ Índices                         ├─ Índices
├─ Backup                          ├─ Backup (DB feature)
├─ Queries complejas               ├─ HQL
├─ Relaciones                      ├─ Relaciones automáticas
└─ Escalabilidad                   └─ Escalable infinitamente
```

---

# 💡 EJERCICIOS PARA PRACTICAR

## Ejercicio 1: Detecta 3 problemas en este código

```java
public class Restaurante {
    private ArrayList<Pedido> pedidos;

    public void agregarPedido() {
        Pedido p = new Pedido(1);
        pedidos.add(p);
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public double calcularTotal() {
        double total = 0;
        for (Pedido p : pedidos) {
            total += p.calcularSubtotal();
        }
        return total;
    }
}
```

<details>
<summary>Respuestas</summary>

**Problema 1: No inicializa ArrayList**
```java
private ArrayList<Pedido> pedidos;  // ❌ null
// Solución:
private ArrayList<Pedido> pedidos = new ArrayList<>();
```

**Problema 2: Expone ArrayList interno**
```java
public ArrayList<Pedido> getPedidos() {
    return pedidos;  // ❌ Cualquiera puede modificar
}
// Solución:
public List<Pedido> getPedidos() {
    return new ArrayList<>(pedidos);  // Copia segura
}
```

**Problema 3: No valida null**
```java
if (pedidos == null || pedidos.isEmpty()) {
    return 0;  // Protección
}
```

</details>

---

## Ejercicio 2: Refactoriza esto con DAO

```java
public class Main {
    public static void main(String[] args) {
        Restaurante r = new Restaurante();
        ArrayList<Pedido> todosLos Pedidos = r.getAllPedidos();

        for (Pedido p : todosPedidos) {
            if (p.getEstado().equals("PAGADO")) {
                System.out.println(p);
            }
        }
    }
}
```

<details>
<summary>Refactorización</summary>

```java
// Antes: Restaurante maneja todo
ArrayList<Pedido> todosPedidos = r.getAllPedidos();

// Después: DAO lo maneja
List<Pedido> pagados = r.obtenerPorEstado("PAGADO");

// O mejor:
PedidoDAO dao = new PedidoDAO();
List<Pedido> pagados = dao.obtenerPorEstado("PAGADO");

// Ventajas:
// ✅ Separación de responsabilidades
// ✅ Fácil cambiar de ArrayList a BD
// ✅ Código más limpio
```

</details>

---

## Ejercicio 3: Escribe un test mental

**Pregunta:** ¿Qué imprime esto?

```java
ArrayList<Pedido> pedidos = new ArrayList<>();
Pedido p1 = new Pedido(1);
p1.cambiarEstado("PAGADO");
pedidos.add(p1);

Pedido p2 = pedidos.get(0);
p2.cambiarEstado("PENDIENTE");

System.out.println(p1.getEstado());
System.out.println(pedidos.get(0).getEstado());
```

<details>
<summary>Respuesta</summary>

Ambas imprimirán **"PENDIENTE"**

Porque:
```
p1 y p2 son la MISMA referencia
     ↓
Cambiar p2 también cambia p1
     ↓
Cambiar pedidos.get(0) también cambia p1
```

Visualización:
```
p1 ──┐
     ├─→ Pedido(1) [estado="PENDIENTE"]
p2 ──┤
     │
pedidos[0] ──┘
```

</details>

---

# 🎯 RESUMEN: PRINCIPIOS CLAVE

1. **Siempre inicializa ArrayList** → Evita NullPointerException
2. **Usa private para datos** → Controlas el acceso
3. **Valida entrada de usuario** → Evita crashes
4. **Separa responsabilidades** → Código mantenible
5. **Usa .equals() para objetos** → No == (referencias)
6. **Devuelve copias, no referencias** → Datos protegidos
7. **No modifiques mientras iteras** → Usa Iterator
8. **Piensa en O(n) vs O(1)** → Performance importa
9. **Usa DAO para escalabilidad** → Fácil cambiar a BD
10. **Valida siempre en BD** → Transacciones importan

---

# 📞 PRÓXIMAS PREGUNTAS QUE TE HARÁ EL CÓDIGO

Cuando escribas código, pregúntate:

- ¿Qué pasa si el usuario ingresa null?
- ¿Qué pasa si ArrayList está vacío?
- ¿Estoy modificando lo que devuelvo?
- ¿Puedo olvidar inicializar esto?
- ¿Es fácil cambiar la lógica después?
- ¿Cuántas queries a BD hace esto?
- ¿Qué pasa si 100 usuarios hacen esto simultáneamente?
- ¿Cómo debuggeo si falla?

**Si puedes responder estas, eres un programador mejor.**

---

**¡Sigue practicando!** 🚀

La programación es 10% sintaxis, 90% lógica. Piensa SIEMPRE antes de escribir código.
