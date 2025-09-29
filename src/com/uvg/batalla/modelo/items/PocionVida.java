package com.uvg.batalla.modelo.items;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import java.util.List;

/**
 * Ítem que restaura puntos de vida a un combatiente aliado.
 * Es un ítem de objetivo único (single target).
 */
public class PocionVida extends Item {
    private int healAmount;
    
    /**
     * Constructor que crea una poción de vida
     * @param quantity Cantidad de pociones
     */
    public PocionVida(int quantity) {
        super("Poción de Vida", "Restaura 30 puntos de vida a un aliado", quantity);
        this.healAmount = 30;
    }
    
    /**
     * Constructor con cantidad de curación personalizada
     * @param quantity Cantidad de pociones
     * @param healAmount Puntos de vida que restaura
     */
    public PocionVida(int quantity, int healAmount) {
        super("Poción de Vida", "Restaura " + healAmount + " puntos de vida a un aliado", quantity);
        this.healAmount = Math.max(1, healAmount);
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
        
        // Verificar que no esté a vida completa
        if (target.getHealth() >= target.getMaxHealth()) {
            return false;
        }
        
        // Aplicar curación
        int vidaActual = target.getHealth();
        int vidaMaxima = target.getMaxHealth();
        int nuevaVida = Math.min(vidaActual + healAmount, vidaMaxima);
        
        target.setHealth(nuevaVida);
        decreaseQuantity();
        
        return true;
    }
    
    /**
     * @return La cantidad de vida que restaura esta poción
     */
    public int getHealAmount() {
        return healAmount;
    }
    
    /**
     * Establece la cantidad de curación de la poción
     * @param healAmount Nueva cantidad de curación
     */
    public void setHealAmount(int healAmount) {
        this.healAmount = Math.max(1, healAmount);
        // Actualizar descripción
        this.description = "Restaura " + healAmount + " puntos de vida a un aliado";
    }
    
    /**
     * Calcula cuánta vida efectivamente curará en un objetivo específico
     * @param target El objetivo a evaluar
     * @return La cantidad de vida que se curaría (puede ser menor al heal amount si está cerca del máximo)
     */
    public int calcularCuracionEfectiva(ICombatiente target) {
        if (target == null || !target.isAlive()) {
            return 0;
        }
        
        int vidaFaltante = target.getMaxHealth() - target.getHealth();
        return Math.min(healAmount, vidaFaltante);
    }
}