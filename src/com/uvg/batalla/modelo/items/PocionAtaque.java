package com.uvg.batalla.modelo.items;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import java.util.List;

/**
 * Ítem que aumenta temporalmente el poder de ataque de un combatiente aliado.
 * Es un ítem de objetivo único (single target).
 */
public class PocionAtaque extends Item {
    private int attackBoost;
    private int duration;
    
    /**
     * Constructor que crea una poción de ataque
     * @param quantity Cantidad de pociones
     */
    public PocionAtaque(int quantity) {
        super("Poción de Ataque", "Aumenta ataque en 10 puntos a un aliado", quantity);
        this.attackBoost = 10;
        this.duration = 3; // Dura 3 turnos (no implementado en esta versión simple)
    }
    
    /**
     * Constructor con boost de ataque personalizado
     * @param quantity Cantidad de pociones
     * @param attackBoost Puntos de ataque que aumenta
     */
    public PocionAtaque(int quantity, int attackBoost) {
        super("Poción de Ataque", "Aumenta ataque en " + attackBoost + " puntos a un aliado", quantity);
        this.attackBoost = Math.max(1, attackBoost);
        this.duration = 3;
    }
    
    @Override
    public boolean use(List<ICombatiente> targets) {
        if (targets == null || targets.isEmpty() || quantity <= 0) {
            return false;
        }
        
        // Afecta solo al primer objetivo (single target)
        ICombatiente target = targets.get(0);
        
        if (!target.isAlive()) {
            return false;
        }
        
        // Aplicar boost de ataque
        int ataqueActual = target.getAttackPower();
        target.setAttackPower(ataqueActual + attackBoost);
        decreaseQuantity();
        
        return true;
    }
    
    /**
     * @return Los puntos de ataque que añade esta poción
     */
    public int getAttackBoost() {
        return attackBoost;
    }
    
    /**
     * @return La duración teórica del efecto (no implementado en esta versión)
     */
    public int getDuration() {
        return duration;
    }
    
    /**
     * Establece el boost de ataque de la poción
     * @param attackBoost Nuevo boost de ataque
     */
    public void setAttackBoost(int attackBoost) {
        this.attackBoost = Math.max(1, attackBoost);
        // Actualizar descripción
        this.description = "Aumenta ataque en " + attackBoost + " puntos a un aliado";
    }
    
    /**
     * Establece la duración del efecto
     * @param duration Nueva duración
     */
    public void setDuration(int duration) {
        this.duration = Math.max(1, duration);
    }
    
    /**
     * Calcula el nuevo ataque que tendría un objetivo después de usar la poción
     * @param target El objetivo a evaluar
     * @return El nuevo poder de ataque que tendría
     */
    public int calcularNuevoAtaque(ICombatiente target) {
        if (target == null || !target.isAlive()) {
            return 0;
        }
        
        return target.getAttackPower() + attackBoost;
    }
}