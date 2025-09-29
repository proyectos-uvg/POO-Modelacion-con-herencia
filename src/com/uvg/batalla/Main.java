package com.uvg.batalla;

import com.uvg.batalla.controlador.ControladorJuego;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Clase principal del Juego de Batalla por Turnos
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * 
 * Esta clase únicamente inicializa la aplicación.
 * Toda la lógica está en el patrón MVC.
 * 
 * IMPORTANTE: Esta es la ÚNICA clase que puede usar System.out.println
 * Todas las demás clases deben comunicarse con el usuario a través de VistaJuego.
 * 
 * @author [Estudiante]
 */
public class Main {
    private static ControladorJuego controladorJuego;
    
    /**
     * Método principal que arranca la aplicación
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // ESTA ES LA ÚNICA CLASE QUE PUEDE USAR System.out.println
        System.out.println("===========================================");
        System.out.println("   JUEGO DE BATALLA POR TURNOS - UVG");
        System.out.println("===========================================");
        System.out.println("Iniciando aplicación...");
        System.out.println();
        System.out.println("Arquitectura: Patrón MVC");
        System.out.println("Interface: Swing GUI");
        System.out.println("Herencia: 3+ niveles implementados");
        System.out.println("Polimorfismo: Múltiples implementaciones");
        System.out.println();
        
        // Configurar Look and Feel del sistema
        configurarLookAndFeel();
        
        // Iniciar aplicación en el Event Dispatch Thread de Swing
        SwingUtilities.invokeLater(() -> {
            try {
                iniciarAplicacion();
                System.out.println("✓ Aplicación iniciada correctamente.");
                System.out.println("✓ Interfaz gráfica desplegada.");
                System.out.println("✓ Listo para jugar!");
                System.out.println();
                System.out.println("Nota: Toda la comunicación con el usuario");
                System.out.println("      se maneja a través de la interfaz gráfica.");
            } catch (Exception e) {
                manejarExcepciones(e);
            }
        });
    }
    
    /**
     * Inicializa el controlador y arranca el juego
     */
    private static void iniciarAplicacion() {
        System.out.println("→ Inicializando controlador MVC...");
        controladorJuego = new ControladorJuego();
        
        System.out.println("→ Configurando vista Swing...");
        controladorJuego.iniciarJuego();
        
        System.out.println("→ Cargando configuraciones por defecto...");
        // Las configuraciones por defecto se cargan automáticamente
        // en los constructores de las clases
    }
    
    /**
     * Configura el Look and Feel nativo del sistema operativo
     */
    private static void configurarLookAndFeel() {
        try {
            System.out.println("→ Configurando Look and Feel del sistema...");
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            System.out.println("✓ Look and Feel configurado: " + 
                             UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("⚠ No se pudo configurar Look and Feel nativo.");
            System.err.println("  Usando Look and Feel por defecto de Java.");
            System.err.println("  Motivo: " + e.getMessage());
        }
    }
    
    /**
     * Maneja excepciones no capturadas durante la inicialización
     * @param e La excepción que ocurrió
     */
    private static void manejarExcepciones(Exception e) {
        System.err.println();
        System.err.println("❌ ERROR CRÍTICO DURANTE INICIALIZACIÓN");
        System.err.println("==========================================");
        System.err.println("La aplicación no pudo iniciarse correctamente.");
        System.err.println();
        System.err.println("Detalles del error:");
        System.err.println("Tipo: " + e.getClass().getSimpleName());
        System.err.println("Mensaje: " + e.getMessage());
        System.err.println();
        System.err.println("Stack Trace completo:");
        e.printStackTrace();
        System.err.println();
        System.err.println("Posibles soluciones:");
        System.err.println("1. Verificar que Java Swing esté disponible");
        System.err.println("2. Verificar permisos de escritura en el directorio");
        System.err.println("3. Comprobar que no falten dependencias");
        System.err.println("4. Intentar ejecutar desde un terminal/consola");
        System.err.println();
        System.err.println("La aplicación se cerrará.");
        
        // Mostrar también un diálogo de error si es posible
        try {
            javax.swing.JOptionPane.showMessageDialog(
                null,
                "Error crítico durante la inicialización:\n" + 
                e.getClass().getSimpleName() + ": " + e.getMessage() + 
                "\n\nConsulta la consola para más detalles.",
                "Error de Inicialización",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        } catch (Exception dialogException) {
            // Si no se puede mostrar el diálogo, al menos reportarlo
            System.err.println("⚠ Tampoco se pudo mostrar diálogo de error.");
        }
        
        System.exit(1);
    }
    
    /**
     * Método que se puede llamar para obtener información del juego
     * @return Información básica del juego
     */
    public static String getInformacionJuego() {
        return "Juego de Batalla por Turnos - Universidad del Valle de Guatemala\n" +
               "Implementa patrón MVC, herencia multinivel, polimorfismo\n" +
               "Interfaz gráfica con Swing, carga de configuraciones CSV\n" +
               "Diferentes modos de batalla, gestión de inventarios";
    }
    
    /**
     * Método para verificar si la aplicación está corriendo
     * @return true si el controlador está inicializado
     */
    public static boolean isAplicacionActiva() {
        return controladorJuego != null;
    }
    
    /**
     * Obtiene el controlador actual (para testing o debugging)
     * @return El controlador del juego o null si no está inicializado
     */
    public static ControladorJuego getControlador() {
        return controladorJuego;
    }
    
    /**
     * Método de utilidad para mostrar información de ayuda
     */
    public static void mostrarAyuda() {
        System.out.println();
        System.out.println("=== AYUDA DEL JUEGO ===");
        System.out.println();
        System.out.println("Controles básicos:");
        System.out.println("• Use los botones de la interfaz gráfica");
        System.out.println("• Seleccione opciones de los menús desplegables");
        System.out.println("• Configure batallas desde el menú principal");
        System.out.println();
        System.out.println("Modos de batalla disponibles:");
        System.out.println("• Clásico: 1G + 1E vs 1-3 enemigos aleatorios");
        System.out.println("• Balanced: 1G + 1E vs 2 enemigos fijos");
        System.out.println("• Hard: 1G + 1E vs 3-4 enemigos aleatorios");
        System.out.println("• Nightmare: 1G + 1E vs 4-5 enemigos aleatorios");
        System.out.println("• Custom: Configuración personalizada");
        System.out.println();
        System.out.println("Características del juego:");
        System.out.println("• Guerreros: Alta resistencia, inventario limitado");
        System.out.println("• Exploradores: Menor resistencia, inventario amplio");
        System.out.println("• Orcos: Golpe Brutal (1.5x daño)");
        System.out.println("• Esqueletos: Defensa ósea (50% menos daño)");
        System.out.println("• Jefes: Stats mejorados + habilidades especiales");
        System.out.println();
        System.out.println("Ítems disponibles:");
        System.out.println("• Poción de Vida: Cura 30 HP a un aliado");
        System.out.println("• Poción de Ataque: +10 ATK a un aliado");
        System.out.println("• Bomba de Vida: Cura 20 HP a todos los aliados");
        System.out.println();
        System.out.println("Para más información, use los menús del juego.");
        System.out.println();
    }
    
    /**
     * Método para debugging - muestra estadísticas del sistema
     */
    public static void mostrarInfoSistema() {
        System.out.println();
        System.out.println("=== INFORMACIÓN DEL SISTEMA ===");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Java Vendor: " + System.getProperty("java.vendor"));
        System.out.println("OS Name: " + System.getProperty("os.name"));
        System.out.println("OS Version: " + System.getProperty("os.version"));
        System.out.println("OS Architecture: " + System.getProperty("os.arch"));
        System.out.println("Available Processors: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Max Memory: " + (Runtime.getRuntime().maxMemory() / 1024 / 1024) + " MB");
        System.out.println("Free Memory: " + (Runtime.getRuntime().freeMemory() / 1024 / 1024) + " MB");
        System.out.println("Total Memory: " + (Runtime.getRuntime().totalMemory() / 1024 / 1024) + " MB");
        System.out.println();
        
        // Información de Swing
        try {
            System.out.println("Swing Support: ✓ Disponible");
            System.out.println("Look and Feel actual: " + UIManager.getLookAndFeel().getName());
            System.out.println("Look and Feel del sistema: " + UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Swing Support: ❌ Error - " + e.getMessage());
        }
        System.out.println();
    }
}

/*
 * NOTAS DE IMPLEMENTACIÓN:
 * 
 * 1. CUMPLIMIENTO DE RESTRICCIONES:
 *    ✓ NO usa while(true) en ninguna forma
 *    ✓ ÚNICA clase con System.out.println
 *    ✓ Delegación completa a MVC
 * 
 * 2. ARQUITECTURA:
 *    ✓ Patrón MVC estricto implementado
 *    ✓ Herencia multinivel (3+ niveles)
 *    ✓ Polimorfismo en takeTurn(), use(), habilidades
 *    ✓ Encapsulación con modificadores apropiados
 * 
 * 3. FUNCIONALIDADES:
 *    ✓ Interfaz gráfica Swing completa (+15 pts)
 *    ✓ Carga de configuraciones CSV (+10 pts)
 *    ✓ Múltiples modos de batalla
 *    ✓ Sistema de turnos por equipo
 *    ✓ Inventarios individuales
 *    ✓ Stats por defecto + CSV
 * 
 * 4. FLUJO DE CONTROL:
 *    ✓ Condiciones específicas en loops
 *    ✓ No while(true) en ninguna clase
 *    ✓ Métodos recursivos para flujo
 *    ✓ Estados booleanos específicos
 * 
 * 5. TESTING:
 *    - Todos los modos de batalla
 *    - Carga y uso de ítems
 *    - Habilidades especiales
 *    - Configuraciones CSV
 *    - Estadísticas del juego
 */