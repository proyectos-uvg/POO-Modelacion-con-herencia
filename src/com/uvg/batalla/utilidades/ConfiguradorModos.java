package com.uvg.batalla.utilidades;

import com.uvg.batalla.modelo.batalla.ConfiguracionBatalla;
import com.uvg.batalla.vista.VistaJuego;

/**
 * Clase utilitaria que configura diferentes modos de batalla.
 * Proporciona configuraciones predefinidas y permite modo personalizado.
 */
public class ConfiguradorModos {
    private VistaJuego vista;
    
    /**
     * Constructor que requiere una referencia a la vista para interacciones
     * @param vista La vista del juego para mostrar diálogos
     */
    public ConfiguradorModos(VistaJuego vista) {
        this.vista = vista;
    }
    
    /**
     * Configura el modo Clásico
     * 1 Guerrero + 1 Explorador vs 1-3 enemigos (aleatorio)
     * @return Configuración del modo clásico
     */
    public ConfiguracionBatalla configurarModoClasico() {
        int enemigos = (int)(Math.random() * 3) + 1; // Entre 1 y 3
        return new ConfiguracionBatalla(1, 1, enemigos, "Clásico");
    }
    
    /**
     * Configura el modo Balanced
     * 1 Guerrero + 1 Explorador vs 2 enemigos (fijo)
     * @return Configuración del modo balanced
     */
    public ConfiguracionBatalla configurarModoBalanced() {
        return new ConfiguracionBatalla(1, 1, 2, "Balanced");
    }
    
    /**
     * Configura el modo Hard
     * 1 Guerrero + 1 Explorador vs 3-4 enemigos (aleatorio)
     * @return Configuración del modo hard
     */
    public ConfiguracionBatalla configurarModoHard() {
        int enemigos = (int)(Math.random() * 2) + 3; // Entre 3 y 4
        return new ConfiguracionBatalla(1, 1, enemigos, "Hard");
    }
    
    /**
     * Configura el modo Nightmare
     * 1 Guerrero + 1 Explorador vs 4-5 enemigos (aleatorio)
     * @return Configuración del modo nightmare
     */
    public ConfiguracionBatalla configurarModoNightmare() {
        int enemigos = (int)(Math.random() * 2) + 4; // Entre 4 y 5
        return new ConfiguracionBatalla(1, 1, enemigos, "Nightmare");
    }
    
    /**
     * Configura un modo personalizado solicitando datos al usuario
     * @return Configuración personalizada del usuario
     */
    public ConfiguracionBatalla configurarModoCustom() {
        int guerreros = solicitarCantidadGuerreros();
        int exploradores = solicitarCantidadExploradores();
        int enemigos = solicitarCantidadEnemigos();
        
        if (validarConfiguracion(guerreros, exploradores, enemigos)) {
            return new ConfiguracionBatalla(guerreros, exploradores, enemigos, "Custom");
        }
        
        // Si la validación falla, retornar configuración por defecto
        return configurarModoClasico();
    }
    
    /**
     * Configura un modo desde un archivo CSV cargado
     * @param nombreModo El nombre del modo a buscar
     * @param configuracionesModos Mapa de configuraciones cargadas
     * @return Configuración del modo especificado o modo clásico si no se encuentra
     */
    public ConfiguracionBatalla configurarModoDesdeCSV(String nombreModo, 
                                                       java.util.Map<String, java.util.Map<String, Object>> configuracionesModos) {
        if (configuracionesModos.containsKey(nombreModo)) {
            java.util.Map<String, Object> config = configuracionesModos.get(nombreModo);
            
            int guerreros = (Integer) config.get("guerreros");
            int exploradores = (Integer) config.get("exploradores");
            int enemigos = (Integer) config.get("enemigos");
            
            if (validarConfiguracion(guerreros, exploradores, enemigos)) {
                return new ConfiguracionBatalla(guerreros, exploradores, enemigos, nombreModo);
            }
        }
        
        // Fallback al modo clásico
        return configurarModoClasico();
    }
    
    /**
     * Solicita al usuario la cantidad de guerreros
     * @return Número de guerreros seleccionados
     */
    private int solicitarCantidadGuerreros() {
        return vista.solicitarCantidad("¿Cuántos Guerreros? (0-3)", 0, 3);
    }
    
    /**
     * Solicita al usuario la cantidad de exploradores
     * @return Número de exploradores seleccionados
     */
    private int solicitarCantidadExploradores() {
        return vista.solicitarCantidad("¿Cuántos Exploradores? (0-3)", 0, 3);
    }
    
    /**
     * Solicita al usuario la cantidad de enemigos
     * @return Número de enemigos seleccionados
     */
    private int solicitarCantidadEnemigos() {
        return vista.solicitarCantidad("¿Cuántos Enemigos? (1-6)", 1, 6);
    }
    
    /**
     * Valida que una configuración sea válida para batalla
     * @param guerreros Número de guerreros
     * @param exploradores Número de exploradores
     * @param enemigos Número de enemigos
     * @return true si la configuración es válida
     */
    private boolean validarConfiguracion(int guerreros, int exploradores, int enemigos) {
        // Debe haber al menos 1 personaje bueno
        if (guerreros + exploradores < 1) {
            vista.mostrarMensaje("Debe haber al menos 1 personaje en tu equipo!");
            return false;
        }
        
        // Debe haber al menos 1 enemigo
        if (enemigos < 1) {
            vista.mostrarMensaje("Debe haber al menos 1 enemigo!");
            return false;
        }
        
        // Verificar límites máximos razonables
        if (guerreros + exploradores > 6) {
            vista.mostrarMensaje("Máximo 6 personajes en total en tu equipo!");
            return false;
        }
        
        if (enemigos > 8) {
            vista.mostrarMensaje("Máximo 8 enemigos!");
            return false;
        }
        
        return true;
    }
    
    /**
     * Obtiene todas las configuraciones de modo predefinidas
     * @return Array de configuraciones disponibles
     */
    public ConfiguracionBatalla[] obtenerModosPredefinidos() {
        return new ConfiguracionBatalla[]{
            configurarModoClasico(),
            configurarModoBalanced(),
            configurarModoHard(),
            configurarModoNightmare()
        };
    }
    
    /**
     * Describe un modo de batalla con sus características
     * @param nombreModo El nombre del modo a describir
     * @return Descripción del modo
     */
    public String describirModo(String nombreModo) {
        switch (nombreModo.toLowerCase()) {
            case "clasico":
            case "clásico":
                return "Modo equilibrado: 1 Guerrero + 1 Explorador vs 1-3 enemigos aleatorios";
            case "balanced":
                return "Modo balanceado: 1 Guerrero + 1 Explorador vs 2 enemigos fijos";
            case "hard":
                return "Modo difícil: 1 Guerrero + 1 Explorador vs 3-4 enemigos aleatorios";
            case "nightmare":
                return "Modo pesadilla: 1 Guerrero + 1 Explorador vs 4-5 enemigos aleatorios";
            case "custom":
                return "Modo personalizado: Tú decides la composición de equipos";
            default:
                return "Modo desconocido";
        }
    }
    
    /**
     * Calcula la dificultad estimada de una configuración
     * @param config La configuración a evaluar
     * @return Valor de dificultad (mayor = más difícil)
     */
    public int calcularDificultad(ConfiguracionBatalla config) {
        int personajesBuenos = config.getTotalPersonajesBuenos();
        int enemigos = config.getCantidadEnemigos();
        
        // Fórmula simple: ratio enemigos/aliados * 10
        double ratio = (double) enemigos / personajesBuenos;
        return (int) (ratio * 10);
    }
    
    /**
     * Recomienda un modo basado en la experiencia del jugador
     * @param esNuevo true si es un jugador nuevo
     * @return Configuración recomendada
     */
    public ConfiguracionBatalla recomendarModo(boolean esNuevo) {
        if (esNuevo) {
            return configurarModoClasico();
        } else {
            return configurarModoBalanced();
        }
    }
}