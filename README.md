# 🟣 FASE 2: Manejo de Excepciones
  > **🏠 [Proyecto Principal](https://github.com/Blancadum/ComandasSOL)**
  >
  > - ✅ [Fase 1](https://github.com/Blancadum/ComandasSOL-fase1)
  > - 🔄 [Fase 2](https://github.com/Blancadum/ComandasSOL-fase2)
  > - [Fase 3](https://github.com/Blancadum/ComandasSOL-fase3)
  > - [Fase 4](https://github.com/Blancadum/ComandasSOL-fase4)
  > - [Fase 5](https://github.com/Blancadum/ComandasSOL-fase5)

## 📚 Objetivo de Esta Fase

Aprender a **manejar errores robustamente** en el sistema de comandas usando:
- ✅ Excepciones personalizadas (extends Exception)
- ✅ Try-catch-finally para manejar errores
- ✅ Validación con throws
- ✅ Mensajes de error informativos

---

## 🎯 Problema a Resolver

En **Fase 1**, si algo salía mal, el programa simplemente retornaba `null` o `false`:

```java
// ❌ FASE 1: No sabemos por qué falló
Plato p = restaurante.buscarPlato(999);
if (p == null) {
    System.out.println("Algo salió mal");  // ¿Qué salió mal exactamente?
}

boolean exito = pedido.agregarItem(null, -5);
if (!exito) {
    System.out.println("No se pudo agregar");  // ¿Por qué falló?
}
```

En **Fase 2**, lanzamos excepciones con información detallada:

```java
// ✅ FASE 2: Sabemos exactamente qué falló
try {
    Plato p = restaurante.buscarPlato(999);  // Lanza PlatoNoEncontradoException
    pedido.agregarItem(p, -5);                // Lanza CantidadInvalidaException
} catch (PlatoNoEncontradoException e) {
    System.out.println("❌ " + e.getMessage());  // Mensaje claro
} catch (CantidadInvalidaException e) {
    System.out.println("❌ " + e.getMessage());  // Mensaje claro
}
```

---

## 🚨 Las 5 Excepciones Personalizadas

### 1. **PlatoNoEncontradoException**

Se lanza cuando buscamos un plato que **no existe** en el menú.

```java
public class PlatoNoEncontradoException extends Exception {
    public PlatoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    public PlatoNoEncontradoException(int id) {
        super("El plato con ID " + id + " no existe en el menú");
    }
}

// Usarla en Restaurante
public Plato buscarPlato(int id) throws PlatoNoEncontradoException {
    for (Plato p : menu) {
        if (p.getId() == id) {
            return p;
        }
    }
    throw new PlatoNoEncontradoException(id);
}
```

---

### 2. **CantidadInvalidaException**

Se lanza cuando la cantidad es **<= 0** o **fuera de rango**.

```java
public class CantidadInvalidaException extends Exception {
    private int cantidadIngresada;

    public CantidadInvalidaException(int cantidad) {
        super("Cantidad inválida: " + cantidad +
              ". Debe ser mayor a 0 y menor a 100");
        this.cantidadIngresada = cantidad;
    }

    public int getCantidadIngresada() { return cantidadIngresada; }
}

// Usarla
public void agregarItem(Plato plato, int cantidad) throws CantidadInvalidaException {
    if (cantidad <= 0 || cantidad > 100) {
        throw new CantidadInvalidaException(cantidad);
    }
    items.add(new DetalleItem(plato, cantidad));
}
```

---

### 3. **EstadoInvalidoException**

Se lanza cuando intentamos cambiar a un estado que **no existe**.

```java
public class EstadoInvalidoException extends Exception {
    public EstadoInvalidoException(String mensaje) {
        super(mensaje);
    }

    public EstadoInvalidoException(String actual, String solicitado) {
        super("No se puede cambiar de " + actual + " a " + solicitado);
    }
}

// Usarla
public void cambiarEstado(String nuevoEstado) throws EstadoInvalidoException {
    if (!nuevoEstado.equals("PENDIENTE") &&
        !nuevoEstado.equals("EN_PREPARACION") &&
        !nuevoEstado.equals("LISTO") &&
        !nuevoEstado.equals("PAGADO")) {
        throw new EstadoInvalidoException(estado, nuevoEstado);
    }
    this.estado = nuevoEstado;
}
```

---

### 4. **PrecioInvalidoException**

Se lanza cuando el precio es **negativo** o **cero**.

```java
public class PrecioInvalidoException extends Exception {
    public PrecioInvalidoException(double precio) {
        super("Precio inválido: " + precio + "€. Debe ser mayor a 0");
    }
}

// Usarla en Plato
public Plato(int id, String nombre, String categoria, double precio)
    throws PrecioInvalidoException {
    if (precio <= 0) {
        throw new PrecioInvalidoException(precio);
    }
    this.precio = precio;
}
```

---

### 5. **PedidoVacioException**

Se lanza cuando intentamos cambiar el estado de un **pedido sin items**.

```java
public class PedidoVacioException extends Exception {
    public PedidoVacioException(int id) {
        super("No se puede cambiar estado: La comanda #" + id + " está vacía");
    }
}

// Usarla
public void cambiarEstado(String nuevoEstado) throws PedidoVacioException {
    if (items.isEmpty()) {
        throw new PedidoVacioException(id);
    }
    this.estado = nuevoEstado;
}
```

---

## 🎓 Conceptos: Try-Catch-Finally

### Sintaxis Básica

```java
try {
    // Código que PUEDE lanzar una excepción
    Plato p = restaurante.buscarPlato(999);
}
catch (PlatoNoEncontradoException e) {
    // Se ejecuta SI se lanza la excepción
    System.out.println("Error: " + e.getMessage());
}
finally {
    // Se ejecuta SIEMPRE
    System.out.println("Operación finalizada");
}
```

---

## 🔗 Comparación: Fase 1 vs Fase 2

| Aspecto | Fase 1 | Fase 2 |
|---------|--------|--------|
| **Búsqueda de plato** | `if (p == null)` | `catch (PlatoNoEncontradoException)` |
| **Validación cantidad** | `if (cantidad <= 0)` | `throw CantidadInvalidaException` |
| **Información del error** | Genérica (null) | Específica (mensaje detallado) |
| **Control de flujo** | Condicionales | Try-catch-finally |

---

## ❓ Preguntas y Respuestas

### P1: ¿Qué es una excepción?
**R:** Es un evento que **interrumpe** el flujo normal. Lanzamos un error que debe ser capturado y manejado, en lugar de retornar null o false.

### P2: ¿Cuál es la diferencia entre `throw` y `throws`?
**R:**
- **`throw`**: Lanzamos una excepción en el código
  ```java
  throw new PlatoNoEncontradoException("No existe");
  ```
- **`throws`**: Declaramos que el método PUEDE lanzar una excepción
  ```java
  public Plato buscarPlato(int id) throws PlatoNoEncontradoException { }
  ```

### P3: ¿Por qué heredar de Exception?
**R:** Para que Java sepa que es una excepción "checked" (obligatorio capturarla).

### P4: ¿Cuándo usar try-catch?
**R:** Cuando llamamos a un método que lanza una excepción.

### P5: ¿Qué es finally?
**R:** Un bloque que se ejecuta **siempre**, aunque haya excepción.

### P6: ¿Qué pasa si no captura la excepción?
**R:** El programa **se detiene** con un error. Es obligatorio capturar excepciones "checked".

### P7: ¿Puedo lanzar múltiples excepciones diferentes?
**R:** Sí, cada una se captura en su propio catch.

### P8: ¿Cuál es el getMessage()?
**R:** El mensaje que pasamos al constructor de la excepción.

### P9: ¿Se pueden anidar try-catch?
**R:** Sí, pero no es recomendable.

### P10: ¿Diferencia entre Exception y RuntimeException?
**R:**
- **Exception**: Obligatorio capturar (checked)
- **RuntimeException**: Opcional capturar (unchecked)

---

## 🚀 Cómo Compilar y Ejecutar

### Paso 1: Compilar

```bash
cd /Users/admin/Desktop/Finales/Comandas/ComandasSOL/fase2-excepciones/src
javac *.java
javac exceptions/*.java
```

### Paso 2: Ejecutar

```bash
java Main
```

---

## 📂 Estructura de Archivos

```
fase2-excepciones/
├── src/
│   ├── Plato.java
│   ├── Pedido.java
│   ├── Restaurante.java        ← Lanza excepciones
│   ├── Main.java               ← Captura excepciones
│   ├── exceptions/             ← Carpeta con excepciones
│   │   ├── PlatoNoEncontradoException.java
│   │   ├── CantidadInvalidaException.java
│   │   ├── EstadoInvalidoException.java
│   │   ├── PrecioInvalidoException.java
│   │   └── PedidoVacioException.java
│   ├── DetalleItem.java
│   ├── Constants.java
│   └── test/
├── README.md
└── ...
```

---

## ✅ Checklist de Aprendizaje

- ✅ Qué es una excepción y por qué usarlas
- ✅ Cómo crear excepciones personalizadas
- ✅ La diferencia entre `throw` y `throws`
- ✅ Cómo usar try-catch para capturar excepciones
- ✅ Cómo usar finally para liberar recursos
- ✅ Múltiples catch para diferentes tipos
- ✅ Cuándo usar excepciones vs null/false

---

## 🔗 Conexión con Fase 3

En **Fase 3 - Anotaciones**, aprenderemos validación **automática** con anotaciones personalizadas en lugar de escribir código de validación explícito.

---

## 🎯 Ejercicios Propuestos

1. Crea `NombreInvalidoException` para nombres vacíos
2. Modifica `Restaurante` para validar pedidos
3. Agrega validación de transiciones de estado lógicas
4. Implementa `mostrarHistorialErrores()`

---

**¡Listo para pasar a Fase 3? ¡Aprenderemos a validar automáticamente!** 🚀
