/**
 * Clase que centraliza todos los mensajes, textos de interfaz y configuraciones
 * constantes del sistema ComandasSOL.
 * * Se utiliza de forma estática en el resto de clases: Constants.NOMBRE_DE_CONSTANTE
 */
public class Constants {

    // --- INFORMACIÓN GENERAL DE LA APLICACIÓN ---
    public static final String APP_NOMBRE = "ComandasSOL";
    public static final String APP_VERSION = "v1.0 - Fase 1 (OOP)";
    public static final String APP_TITULO = "\n🍽️  === " + APP_NOMBRE.toUpperCase() + " - GESTIÓN DE RESTAURANTE ===";

    // --- MENSAJES DE ERROR Y VALIDACIÓN (Excepciones) ---
    public static final String ERROR_NOMBRE_VACIO = "❌ Error: El nombre del plato no puede estar vacío.";
    public static final String ERROR_PRECIO_NEGATIVO = "❌ Error: El precio no puede ser negativo.";
    public static final String ERROR_CANTIDAD_INVALIDA = "❌ Error: La cantidad debe ser al menos 1 ración.";
    public static final String ERROR_OPCION_INVALIDA = "⚠️  Opción no reconocida. Por favor, elija un número del menú.";
    public static final String ERROR_INPUT_NUMERICO = "⚠️  Error: Se requiere un número entero válido.";
    public static final String ERROR_PLATO_NO_ENCONTRADO = "❌ Error: No existe ningún plato con el ID proporcionado.";
    public static final String ERROR_MESA_INVALIDA = "❌ Error: El número de mesa no es válido.";

    // --- MENÚ PRINCIPAL (Interfaz Main.java) ---
    public static final String MENU_OPCION_1 = "1. 📖 Ver Carta / Menú";
    public static final String MENU_OPCION_2 = "2. 🆕 Nueva Comanda (Abrir Mesa)";
    public static final String MENU_OPCION_3 = "3. 📝 Consultar Pedidos Activos";
    public static final String MENU_OPCION_4 = "4. 🔄 Cambiar Estado de Pedido";
    public static final String MENU_OPCION_5 = "5. 💰 Ver Recaudación (Caja)";
    public static final String MENU_OPCION_6 = "6. 🎓 Realizar Examen OOP (Fase 1)";
    public static final String MENU_OPCION_7 = "7. 🚪 Salir del Sistema";
    public static final String PROMPT_SELECCION = "👉 Seleccione una acción: ";

    // --- ENTRADA DE DATOS (Prompts de Scanner) ---
    public static final String PROMPT_MESA = "📍 Introduzca el número de mesa: ";
    public static final String PROMPT_ID_PLATO = "🆔 ID del plato a añadir (0 para cerrar comanda): ";
    public static final String PROMPT_CANTIDAD = "🔢 Cantidad de raciones: ";
    public static final String PROMPT_ID_PEDIDO = "❓ ID de la comanda a modificar: ";
    public static final String PROMPT_ESTADO_NUEVO = "🔄 Nuevo estado (1: PENDIENTE, 2: PREPARANDO, 3: LISTO): ";

    // --- CATEGORÍAS DEL MENÚ (Plato.java) ---
    public static final String CAT_ENTRANTES = "Entrantes";
    public static final String CAT_PRINCIPALES = "Platos Principales";
    public static final String CAT_BEBIDAS = "Bebidas";
    public static final String CAT_POSTRES = "Postres";

 

    // --- ESTADOS DE LA COMANDA (Pedido.java) ---
    public static final String ESTADO_PENDIENTE = "PENDIENTE";
    public static final String ESTADO_PREPARANDO = "EN PREPARACIÓN";
    public static final String ESTADO_LISTO = "LISTO PARA SERVIR";

    // --- SEPARADORES Y CABECERAS VISUALES ---
    public static final String SEP_SIMPLE = "------------------------------------------";
    public static final String SEP_DOBLE = "==========================================";
    public static final String CABECERA_CARTA = "\n📜 --- CARTA DISPONIBLE ---";
    public static final String CABECERA_COMANDAS = "\n📋 --- COMANDAS EN CURSO ---";
    public static final String CABECERA_CAJA = "\n💵 --- RESUMEN DE CAJA ---";
    public static final String TICKET_TOTAL = "TOTAL COMANDA: ";

    // --- MENSAJES DE ÉXITO Y SISTEMA ---
    public static final String MSG_BIENVENIDA = "Iniciando sistema... ¡Buen servicio!";
    public static final String MSG_DESPEDIDA = "Saliendo de " + APP_NOMBRE + ". ¡Hasta pronto!";
    public static final String MSG_EXITO_REGISTRO = "✅ Comanda registrada correctamente.";
    public static final String MSG_EXITO_ESTADO = "✅ El estado ha sido actualizado.";
    public static final String MSG_LISTA_VACIA = "No hay datos registrados en este momento.";
}