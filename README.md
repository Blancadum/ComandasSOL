  > **🏠 [Proyecto Principal](https://github.com/Blancadum/ComandasSOL)**
  >
  > - ✅ [Fase 1](https://github.com/Blancadum/ComandasSOL-fase1)
  > - ✅ [Fase 2](https://github.com/Blancadum/ComandasSOL-fase2)
  > - ✅ [Fase 3](https://github.com/Blancadum/ComandasSOL-fase3)
  > - 🔄 [Fase 4](https://github.com/Blancadum/ComandasSOL-fase4)
  > - [Fase 5](https://github.com/Blancadum/ComandasSOL-fase5)

# 🟠 FASE 3: Anotaciones y Reflection API

## 📚 Objetivo de Esta Fase

Aprender a usar **anotaciones personalizadas** y **Reflection API** para validar automáticamente sin código explícito:
- ✅ Crear anotaciones personalizadas (@ValidarPositivo, @ValidarLongitud, etc)
- ✅ Usar @Target y @Retention
- ✅ Reflection API: inspeccionar campos anotados
- ✅ Validación automática en constructores

---

## 🎯 Problema: Validación Repetitiva

En **Fase 2**, escribimos validaciones manuales:

```java
// ❌ FASE 2: Código repetitivo
public Plato(int id, String nombre, String categoria, double precio) {
    if (nombre == null || nombre.isEmpty()) {  // Validar nombre
        throw new IllegalArgumentException("...");
    }
    if (nombre.length() > 50) {  // Validar longitud
        throw new IllegalArgumentException("...");
    }
    if (precio <= 0) {  // Validar precio positivo
        throw new IllegalArgumentException("...");
    }
    // ... más validaciones ...
}
```

**Problema:** Mucho código boilerplate, repetitivo y difícil de mantener.

En **Fase 3**, usamos **anotaciones** para validar automáticamente:

```java
// ✅ FASE 3: Anotaciones + Reflection
public class Plato {
    @ValidarLongitud(minimo = 2, maximo = 50)
    private String nombre;

    @ValidarPositivo
    private double precio;

    @ValidarRango(minimo = 1, maximo = 100)
    private int cantidad;

    public Plato(int id, String nombre, String categoria, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        // ¡Validación automática!
        ValidadorReflection.validar(this);  // Una sola línea
    }
}
```

---

## 🔍 Anotaciones Personalizadas

### 1. **@ValidarPositivo**

Valida que un número sea **> 0**.

```java
@Target(ElementType.FIELD)  // Se aplica a campos
@Retention(RetentionPolicy.RUNTIME)  // Disponible en runtime
public @interface ValidarPositivo {
    // Sin parámetros, solo indica que debe ser > 0
}

// Usar
public class Plato {
    @ValidarPositivo
    private double precio;  // Debe ser > 0
}
```

---

### 2. **@ValidarLongitud**

Valida que un String tenga longitud entre **min** y **max**.

```java
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidarLongitud {
    int minimo() default 1;
    int maximo() default 100;
}

// Usar
public class Plato {
    @ValidarLongitud(minimo = 2, maximo = 50)
    private String nombre;  // Entre 2 y 50 caracteres
}
```

---

### 3. **@ValidarRango**

Valida que un número esté entre **min** y **max**.

```java
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidarRango {
    int minimo() default 0;
    int maximo() default 100;
}

// Usar
public class Pedido {
    @ValidarRango(minimo = 1, maximo = 100)
    private int cantidad;  // Entre 1 y 100
}
```

---

## 🔧 ValidadorReflection: La Magia

Esta clase usa **Reflection** para inspeccionar todas las anotaciones de un objeto:

```java
import java.lang.reflect.Field;

public class ValidadorReflection {
    /**
     * Valida todos los campos anotados de un objeto
     */
    public static boolean validar(Object objeto) throws IllegalArgumentException {
        // Obtener todos los campos de la clase
        Field[] campos = objeto.getClass().getDeclaredFields();

        for (Field campo : campos) {
            // Permitir acceso a campos privados
            campo.setAccessible(true);

            try {
                // Verificar si tiene anotación @ValidarPositivo
                if (campo.isAnnotationPresent(ValidarPositivo.class)) {
                    double valor = campo.getDouble(objeto);
                    if (valor <= 0) {
                        throw new IllegalArgumentException(
                            "Campo " + campo.getName() + " debe ser positivo"
                        );
                    }
                }

                // Verificar si tiene anotación @ValidarLongitud
                if (campo.isAnnotationPresent(ValidarLongitud.class)) {
                    ValidarLongitud anotacion = campo.getAnnotation(ValidarLongitud.class);
                    String valor = (String) campo.get(objeto);
                    int longitud = valor.length();

                    if (longitud < anotacion.minimo() || longitud > anotacion.maximo()) {
                        throw new IllegalArgumentException(
                            "Campo " + campo.getName() +
                            " debe tener entre " + anotacion.minimo() +
                            " y " + anotacion.maximo() + " caracteres"
                        );
                    }
                }

                // Verificar si tiene anotación @ValidarRango
                if (campo.isAnnotationPresent(ValidarRango.class)) {
                    ValidarRango anotacion = campo.getAnnotation(ValidarRango.class);
                    int valor = campo.getInt(objeto);

                    if (valor < anotacion.minimo() || valor > anotacion.maximo()) {
                        throw new IllegalArgumentException(
                            "Campo " + campo.getName() +
                            " debe estar entre " + anotacion.minimo() +
                            " y " + anotacion.maximo()
                        );
                    }
                }

            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        return true;
    }
}
```

---

## 💡 Conceptos Clave

### @Target y @Retention

```java
@Target(ElementType.FIELD)  // Solo para campos (no métodos, no clases)
@Retention(RetentionPolicy.RUNTIME)  // Disponible en runtime (para Reflection)
public @interface MiAnotacion { }
```

- **@Target**: Dónde se puede usar (FIELD, METHOD, CLASS, PARAMETER, etc)
- **@Retention**: Cuándo está disponible (SOURCE, CLASS, RUNTIME)

### Reflection API

```java
// Obtener todos los campos
Field[] campos = objeto.getClass().getDeclaredFields();

// Acceder a un campo privado
campo.setAccessible(true);

// Obtener el valor
Object valor = campo.get(objeto);

// Verificar si tiene una anotación
boolean tiene = campo.isAnnotationPresent(MiAnotacion.class);

// Obtener la anotación
MiAnotacion anotacion = campo.getAnnotation(MiAnotacion.class);
```

---

## ❓ Preguntas y Respuestas

### P1: ¿Por qué usar anotaciones en lugar de validación manual?
**R:** Las anotaciones permiten **separar la validación de la lógica**. El código es más limpio y mantenible. Además, puedes cambiar las reglas de validación sin modificar el constructor.

### P2: ¿Qué es Reflection?
**R:** Es la capacidad de **inspeccionar y modificar clases en runtime**. Puedes obtener información sobre campos, métodos, anotaciones, etc., sin conocerlos de antemano.

### P3: ¿Cuál es la diferencia entre @Target(FIELD) y @Target(METHOD)?
**R:**
- **FIELD**: La anotación se puede aplicar a campos (atributos)
- **METHOD**: La anotación se puede aplicar a métodos
- **CLASS**: La anotación se puede aplicar a clases

### P4: ¿Qué significa @Retention(RUNTIME)?
**R:** Significa que la anotación estará disponible **durante la ejecución del programa**. Esto permite que Reflection la lea.

### P5: ¿Cómo se usa field.setAccessible(true)?
**R:** Permite **acceder a campos privados** usando Reflection. Sin esto, te daría un error de permiso.

### P6: ¿Cómo obtengo el valor de un campo privado?
**R:**
```java
Field campo = clase.getDeclaredField("nombre");
campo.setAccessible(true);
Object valor = campo.get(objeto);  // Obtener valor
campo.set(objeto, nuevoValor);     // Establecer valor
```

### P7: ¿Puedo crear anotaciones con múltiples parámetros?
**R:** Sí:
```java
@interface MiAnotacion {
    String mensaje();  // Parámetro obligatorio
    int max() default 100;  // Parámetro con valor por defecto
}

// Usar
@MiAnotacion(mensaje = "Error", max = 50)
private int numero;
```

### P8: ¿Qué pasa si la validación falla?
**R:** Se lanza una excepción (IllegalArgumentException en nuestro caso).
```java
try {
    Plato p = new Plato(...);  // Valida automáticamente
} catch (IllegalArgumentException e) {
    System.out.println("Error: " + e.getMessage());
}
```

### P9: ¿Cómo valido un objeto después de creado?
**R:**
```java
Plato p = new Plato(...);
ValidadorReflection.validar(p);  // Validar en cualquier momento
```

### P10: ¿Es mejor usar anotaciones o excepciones?
**R:** **Ambas.** Las anotaciones definen las reglas de validación. Reflection las aplica y lanza excepciones si fallan.

---

## 🚀 Cómo Compilar y Ejecutar

### Paso 1: Crear las anotaciones

Crea archivos:
- `ValidarPositivo.java`
- `ValidarLongitud.java`
- `ValidarRango.java`

### Paso 2: Crear ValidadorReflection

Crea `ValidadorReflection.java` que implemente la lógica de validación.

### Paso 3: Anotar las clases

Usa las anotaciones en `Plato.java` y `Pedido.java`:

```java
public class Plato {
    @ValidarLongitud(minimo = 2, maximo = 50)
    private String nombre;

    @ValidarPositivo
    private double precio;
}
```

### Paso 4: Compilar y ejecutar

```bash
cd /Users/admin/Desktop/Finales/Comandas/ComandasSOL/fase3-anotaciones/src
javac *.java
java Main
```

---

## 📊 Comparación: Fase 2 vs Fase 3

| Aspecto | Fase 2 | Fase 3 |
|---------|--------|--------|
| **Validación** | Código manual en constructor | Anotaciones + Reflection |
| **Líneas de código** | Muchas validaciones explícitas | Una línea: `ValidadorReflection.validar(this)` |
| **Mantenibilidad** | Repetitivo, difícil de cambiar | Centralizado, fácil de cambiar |
| **Flexibilidad** | Ajustar reglas = modificar código | Ajustar reglas = cambiar parámetros de anotaciones |

---

## ✅ Checklist de Aprendizaje

- ✅ Qué son las anotaciones y para qué sirven
- ✅ Cómo crear anotaciones personalizadas
- ✅ @Target y @Retention
- ✅ Qué es Reflection API
- ✅ Cómo inspeccionar campos con Reflection
- ✅ Cómo validar automáticamente
- ✅ Metaprogramación en Java

---

## 🔗 Conexión con Fase 4

En **Fase 4 - Patrón DAO**, aprenderemos:
- **Interfaces DAO** para abstracción de datos
- **Implementaciones en memoria** de los DAOs
- Separación entre lógica y persistencia

---

## 🎯 Ejercicios Propuestos

1. Crea `@NoVacio` que valide que un String no sea vacío
2. Crea `@Email` que valide formato de email
3. Implementa `@MaxCantidad` para limitar cantidad de items
4. Agrega validación de categoría válida con anotaciones

---

**¡Listo para pasar a Fase 4? ¡Aprenderemos el patrón DAO!** 🚀
