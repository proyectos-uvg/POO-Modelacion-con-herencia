package com.uvg.batalla.modelo.items;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import java.util.List;

/**
 * Ítem que cura puntos de vida a todos los combatientes aliados en el área.
 * Es un ítem de área de efecto (AoE - Area of Effect).
 */
public class BombaVida extends Item {
    private int healAmount;
    
    /**
     * Constructor que crea una bomba de vida
     * @param quantity Cantidad de bombas
     */
    public BombaVida(int quantity) {
        super("Bomba de Vida", "Cura 20 HP a todos los aliados", quantity);
        this.healAmount = 20;
    }
    
    /**
     * Constructor con cantidad de curación personalizada
     * @param quantity Cantidad de bombas
     * @param healAmount Puntos de vida que restaura a cada aliado
     */
    public BombaVida(int quantity, int healAmount) {
        super("Bomba de Vida", "Cura " + healAmount + " HP a todos los aliados", quantity);
        this.healAmount = Math.max(1, healAmount);
    }
    
    @Override
    public boolean use(List<ICombatiente> targets) {
        if (targets == null || targets.isEmpty() || quantity <= 0) {
            return false;
        }
        
        // Afecta a TODOS los objetivos (AoE)
        boolean almenosUnoCurado = false;
        
        for (ICombatiente target : targets) {
            if (target.isAlive()) {
                int vidaActual = target.getHealth();
                int vidaMaxima = target.getMaxHealth();
                
                // Solo curar si no está a vida completa
                if (vidaActual < vidaMaxima) {
                    int nuevaVida = Math.min(vidaActual + healAmount, vidaMaxima);
                    target.setHealth(nuevaVida);
                    almenosUnoCurado = true;
                }
            }
        }
        
        // Solo consumir la bomba si al menos curó a alguien
        if (almenosUnoCurado) {
            decreaseQuantity();
            return true;
        }
        
        return false;
    }
    
    /**
     * @return La cantidad de vida que restaura esta bomba a cada aliado
     */
    public int getHealAmount() {
        return healAmount;
    }
    
    /**
     * Establece la cantidad de curación de la bomba
     * @param healAmount Nueva cantidad de curación
     */
    public void setHealAmount(int healAmount) {
        this.healAmount = Math.max(1, healAmount);
        // Actualizar descripción
        this.description = "Cura " + healAmount + " HP a todos los aliados";
    }
    
    /**
     * Calcula cuántos aliados serían afectados y la curación total
     * @param targets Lista de posibles objetivos
     * @return Array con [aliados afectados, curación total aplicada]
     */
    public int[] calcularEfectoTotal(List<ICombatiente> targets) {
        if (targets == null || targets.isEmpty()) {
            return new int[]{0, 0};
        }
        
        int aliadosAfectados = 0;
        int curacionTotal = 0;
        
        for (ICombatiente target : targets) {
            if (target.isAlive()) {
                int vidaActual = target.getHealth();
                int vidaMaxima = target.getMaxHealth();
                
                if (vidaActual < vidaMaxima) {
                    int curacionEfectiva = Math.min(healAmount, vidaMaxima - vidaActual);
                    aliadosAfectados++;
                    curacionTotal += curacionEfectiva;
                }
            }
        }
        
        return new int[]{aliadosAfectados, curacionTotal};
    }
    
    /**
     * Verifica si la bomba tendría algún efecto en los objetivos dados
     * @param targets Lista de posibles objetivos
     * @return true si al menos un aliado se beneficiaría
     */
    public boolean tendraEfecto(List<ICombatiente> targets) {
        if (targets == null || targets.isEmpty()) {
            return false;
        }
        
        for (ICombatiente target : targets) {
            if (target.isAlive() && target.getHealth() < target.getMaxHealth()) {
                return true;
            }
        }
        
        return false;
    }
}