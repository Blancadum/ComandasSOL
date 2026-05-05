package test.java;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * TEST DE COMPRENSIÓN - FASE 1: OOP BÁSICO
 *
 * Un cuestionario interactivo que verifica comprensión de:
 * - Conceptos teóricos de Java (OOP, encapsulación, etc.)
 * - Conceptos del proyecto (Plato, Pedido, Restaurante)
 * - Aplicación práctica del código
 */
public class Examen1 {

    private Scanner scanner;
    private int puntuacion = 0;
    private int totalPreguntas = 0;
    private ArrayList<String> conceptosDebiles = new ArrayList<>();

    public Examen1() {
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("\n" +
            "╔════════════════════════════════════════════════════╗\n" +
            "║  🎓 TEST DE COMPRENSIÓN - FASE 1: OOP BÁSICO        ║\n" +
            "║  Tiempo estimado: 10 minutos                       ║\n" +
            "╚════════════════════════════════════════════════════╝\n");

        System.out.println("Instrucciones:");
        System.out.println("- Responde las preguntas escribiendo la letra (a/b/c/d)");
        System.out.println("- Obtendrás retroalimentación inmediata");
        System.out.println("- Al final: puntuación + áreas a reforzar\n");

        System.out.print("¿Listo para comenzar? (s/n): ");
        String respuesta = scanner.nextLine().toLowerCase();
        if (!respuesta.equals("s")) {
            System.out.println("Test cancelado.");
            return;
        }

        // Hacer preguntas teóricas
        hacerPreguntasTeorias();

        // Hacer preguntas del proyecto
        hacerPreguntasProyecto();

        // Hacer preguntas prácticas
        hacerPreguntasPracticas();

        // Mostrar resultados
        mostrarResultados();
    }

    private void hacerPreguntasTeorias() {
        System.out.println("\n" +
            "═════════════════════════════════════════════════════\n" +
            "  SECCIÓN 1: TEORÍA DE JAVA\n" +
            "═════════════════════════════════════════════════════\n");

        // Pregunta 1
        mostrarPregunta(
            "P1. ¿Qué es la ENCAPSULACIÓN en Java?",
            "a) Guardar datos en variables privadas y acceder vía métodos públicos",
            "b) Usar variables públicas para acceso directo",
            "c) Crear muchas clases diferentes",
            "d) Compilar el código correctamente",
            "a",
            "✅ Correcto. La encapsulación protege los datos internos.",
            "❌ Incorrecto. La encapsulación es el principio de usar private/public.",
            "Revisa: Plato.java (nota los 'private' y los getters)"
        );

        // Pregunta 2
        mostrarPregunta(
            "P2. ¿Cuál es la diferencia entre un atributo y un getter?",
            "a) Son lo mismo",
            "b) Un atributo es privado; un getter es público y controla el acceso",
            "c) Un getter es más rápido",
            "d) No hay diferencia, es redundante",
            "b",
            "✅ Correcto. Los getters proporcionan acceso controlado.",
            "❌ Incorrecto. Observa cómo Plato usa private atributos y public getters.",
            "Revisa: Plato.java líneas 2-6 (atributos) y 17-21 (getters)"
        );

        // Pregunta 3
        mostrarPregunta(
            "P3. ¿Qué es un CONSTRUCTOR?",
            "a) Un método especial que se ejecuta al crear un objeto",
            "b) Un método para imprimir en pantalla",
            "c) Un método que no retorna nada",
            "d) Igual a cualquier otro método",
            "a",
            "✅ Correcto. El constructor inicializa el objeto con valores.",
            "❌ Incorrecto. El constructor se llama automáticamente al hacer 'new'.",
            "Revisa: Pedido.java línea 151 (constructor public Pedido)"
        );

        // Pregunta 4
        mostrarPregunta(
            "P4. ¿Cuándo se ejecuta el constructor de una clase?",
            "a) Cuando se crea una instancia con 'new'",
            "b) Cuando se llama un getter",
            "c) Cuando se compila el código",
            "d) Nunca se ejecuta automáticamente",
            "a",
            "✅ Correcto. 'new Plato(...)' ejecuta automáticamente el constructor.",
            "❌ Incorrecto. El constructor se invoca al crear un objeto new.",
            "Revisa: Restaurante.java línea 34 (new Plato)"
        );
    }

    private void hacerPreguntasProyecto() {
        System.out.println("\n" +
            "═════════════════════════════════════════════════════\n" +
            "SECCIÓN 2: CONCEPTO DEL PROYECTO\n" +
            "═════════════════════════════════════════════════════\n");

        // Pregunta 5
        mostrarPregunta(
            "P5. ¿Cuál es la diferencia entre Plato y Pedido?",
            "a) Son lo mismo, solo nombres diferentes",
            "b) Plato = lugar físico; Pedido = compra realizada",
            "c) Plato es temporal, Pedido es permanente",
            "d) No hay diferencia técnica",
            "b",
            "✅ Correcto. Plato existe siempre; Pedido solo cuando se compra.",
            "❌ Incorrecto. Son conceptos distintos del dominio.",
            "Revisa: Plato.java vs Pedido.java (comentarios en líneas 1-45)"
        );

        // Pregunta 6
        mostrarPregunta(
            "P6. ¿Por qué necesitamos un ID único en cada Pedido?",
            "a) Para decoración del código",
            "b) Para identificar y cancelar una compra específica",
            "c) No es necesario, es redundante",
            "d) Para la fecha de compra",
            "b",
            "✅ Correcto. El ID permite buscar y cancelar compras individuales.",
            "❌ Incorrecto. El ID es esencial para gestionar compras.",
            "Revisa: Pedido.java línea 96 (private int id) y Restaurante.java línea 91"
        );

        // Pregunta 7
        mostrarPregunta(
            "P7. ¿Qué responsabilidad tiene la clase Restaurante?",
            "a) Gestionar todo: asientos, entradas, validaciones",
            "b) Solo crear objetos",
            "c) Solo mostrar la interfaz",
            "d) Solo almacenar datos",
            "a",
            "✅ Correcto. Restaurante es el gestor central del negocio.",
            "❌ Incorrecto. Restaurante coordina todas las operaciones.",
            "Revisa: Restaurante.java (comprarPedido, cancelarPedido, etc.)"
        );
    }

    private void hacerPreguntasPracticas() {
        System.out.println("\n" +
            "═════════════════════════════════════════════════════\n" +
            "SECCIÓN 3: APLICACIÓN PRÁCTICA\n" +
            "═════════════════════════════════════════════════════\n");

        // Pregunta 8
        mostrarPregunta(
            "P8. ¿Cómo acceder al precio de un asiento desde Main?",
            "a) asiento.precio (acceso directo)",
            "b) asiento.getPrecio() (mediante getter)",
            "c) asiento.setPrecio() (setter)",
            "d) No es posible acceder al precio",
            "b",
            "✅ Correcto. Usamos el getter getPrecio().",
            "❌ Incorrecto. Como precio es private, usamos el getter.",
            "Revisa: Plato.java línea 20 (public double getPrecio())"
        );

        // Pregunta 9
        mostrarPregunta(
            "P9. ¿Dónde se guarda la lista de todas las entradas vendidas?",
            "a) En un archivo de texto",
            "b) En la variable 'entradas' de Restaurante",
            "c) En cada objeto Plato",
            "d) En Main",
            "b",
            "✅ Correcto. Restaurante.entradas es un ArrayList de Pedido.",
            "❌ Incorrecto. Restaurante gestiona todas las compras.",
            "Revisa: Restaurante.java línea 8 (private ArrayList<Pedido> entradas)"
        );

        // Pregunta 10
        mostrarPregunta(
            "P10. ¿Qué tipo de dato es Restaurante.asientos?",
            "a) ArrayList",
            "b) Matriz bidimensional (array 2D)",
            "c) HashMap",
            "d) LinkedList",
            "b",
            "✅ Correcto. Es una matriz Plato[10][8].",
            "❌ Incorrecto. Se usa matriz para estructura de asientos.",
            "Revisa: Restaurante.java línea 14 (Plato[][] asientos)"
        );
    }

    private void mostrarPregunta(String pregunta, String opA, String opB, String opC, String opD,
                                 String respuestaCorrecta, String mensajeOK, String mensajeError,
                                 String sugerencia) {
        totalPreguntas++;
        System.out.println("\n" + pregunta);
        System.out.println(opA);
        System.out.println(opB);
        System.out.println(opC);
        System.out.println(opD);

        System.out.print("\nTu respuesta (a/b/c/d): ");
        String respuesta = scanner.nextLine().toLowerCase().trim();

        if (respuesta.equals(respuestaCorrecta)) {
            puntuacion++;
            System.out.println("\n" + mensajeOK);
        } else {
            System.out.println("\n" + mensajeError);
            System.out.println("\n💡 Sugerencia: " + sugerencia);

            // Registrar concepto débil
            String concepto = pregunta.substring(pregunta.indexOf(".") + 2, pregunta.length() - 1);
            conceptosDebiles.add(concepto);
        }
    }

    private void mostrarResultados() {
        System.out.println("\n" +
            "╔════════════════════════════════════════════════════╗\n" +
            "║  📊 RESULTADOS FINALES                            ║\n" +
            "╚════════════════════════════════════════════════════╝\n");

        int porcentaje = (puntuacion * 100) / totalPreguntas;

        System.out.println("Puntuación: " + puntuacion + "/" + totalPreguntas);
        System.out.println("Porcentaje: " + porcentaje + "%\n");

        // Evaluación
        if (porcentaje >= 90) {
            System.out.println("🏆 ¡EXCELENTE! Dominas OOP y el proyecto perfectamente.");
        } else if (porcentaje >= 75) {
            System.out.println("👍 ¡BIEN! Tienes buena comprensión, pero refuerza algunos conceptos.");
        } else if (porcentaje >= 60) {
            System.out.println("📚 ACEPTABLE. Necesitas repasar algunos conceptos teóricos.");
        } else {
            System.out.println("⚠️  NECESITA MEJORA. Te recomendamos revisar la teoría de OOP.");
        }

        // Áreas de mejora
        if (!conceptosDebiles.isEmpty()) {
            System.out.println("\n📌 CONCEPTOS A REFORZAR:");
            for (String concepto : conceptosDebiles) {
                System.out.println("  ❌ " + concepto);
            }

            System.out.println("\n💡 RECOMENDACIONES:");
            System.out.println("  1. Lee los comentarios detallados en Plato.java, Pedido.java");
            System.out.println("  2. Estudia cómo se usan getters y constructores");
            System.out.println("  3. Experimenta: modifica el código y ve qué pasa");
            System.out.println("  4. Intenta hacer el test nuevamente\n");
        } else {
            System.out.println("\n🎉 ¡Listo para pasar a Fase 2 (Excepciones)!\n");
        }
    }

    public static void main(String[] args) {
        Examen1 test = new Examen1();
        test.iniciar();
    }
}
