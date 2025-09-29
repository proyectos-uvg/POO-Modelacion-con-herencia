package com.uvg.batalla.modelo.combatientes.jugadores;

import com.uvg.batalla.modelo.batalla.Batalla;

/**
 * Clase concreta que representa al personaje tipo Guerrero.
 * Los Guerreros tienen alta resistencia y ataque moderado, pero poco espacio de inventario.
 */
public class Guerrero extends Jugador {
    // Stats por defecto (fallback)
    private static final int HEALTH_DEFAULT = 100;
    private static final int ATTACK_DEFAULT = 25;
    private static final int MAX_ITEMS_DEFAULT = 3;
    
    // Stats actuales (pueden ser sobrescritos por CSV)
    private static int healthBase = HEALTH_DEFAULT;
    private static int attackBase = ATTACK_DEFAULT;
    private static int maxItemsBase = MAX_ITEMS_DEFAULT;
    
    /**
     * Constructor que crea un Guerrero con los stats configurados
     * @param name Nombre del guerrero
     */
    public Guerrero(String name) {
        super(name, healthBase, attackBase, maxItemsBase);
    }
    
    /**
     * Método para actualizar stats desde CSV
     * @param health Vida base
     * @param attack Ataque base
     * @param maxItems Capacidad máxima de ítems
     */
    public static void setStatsFromCSV(int health, int attack, int maxItems) {
        healthBase = health;
        attackBase = attack;
        maxItemsBase = maxItems;
    }
    
    /**
     * Resetea los stats a los valores por defecto
     */
    public static void resetToDefaults() {
        healthBase = HEALTH_DEFAULT;
        attackBase = ATTACK_DEFAULT;
        maxItemsBase = MAX_ITEMS_DEFAULT;
    }
    
    /**
     * @return Los stats base actuales del Guerrero
     */
    public static int[] getCurrentBaseStats() {
        return new int[]{healthBase, attackBase, maxItemsBase};
    }
    
    @Override
    public void takeTurn(Batalla batalla) {
        // Este método NO se llama directamente
        // El controlador maneja el turno del jugador a través de la vista
        // Este método existe por el contrato de ICombatiente
    }
    
    @Override
    public String displayMessage(String type) {
        switch (type) {
            case "start":
                return getName() + " el Guerrero entra al campo de batalla con su armadura reluciente!";
            case "death":
                return getName() + " ha caído en combate como un verdadero guerrero...";
            case "victory":
                return getName() + " se alza victorioso blandiendo su espada al aire!";
            default:
                return "";
        }
    }
}