# Proyecto Android: Agenda y Calculadora

Esta es una aplicación móvil para Android desarrollada de forma nativa en Java.

## Características Principales
*   **Gestor de Usuarios (Agenda):** Registro detallado de usuarios, incluyendo datos personales, cédula, y selección interactiva de arrays de *Gustos* y *Preferencias*.
*   **Buscador y Modificación:** Capacidad para buscar contactos existentes por número de cédula y modificar su información en tiempo real a través de un sistema de búsqueda interna `for-each`.
*   **Calculadora Interactiva:** Una calculadora funcional que evalúa expresiones complejas y almacena un historial visual de las operaciones.
*   **Sistema de Roles (NUEVO):** Pantalla de bienvenida que exige el registro (vía rol de administrador) e inicio de sesión para acceder al menú de herramientas.
*   **Transmisión de Datos Inter-Activities:** Uso extendido de Intents para pasar arrays de objetos usando la interfaz `Serializable` y capturando resultados usando `ActivityResultLauncher`.

## Desarrollo
*   **Lenguaje:** Java 11.
*   **UI:** Vistas nativas clásicas (XML, GridLayout y LinearLayout).
*   **Librería Externa:** `exp4j:0.4.8` para el intérprete matemático de la calculadora.
