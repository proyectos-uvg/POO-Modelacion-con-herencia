package com.uvg.batalla.modelo.combatientes;

import com.uvg.batalla.modelo.batalla.Batalla;

/**
 * Interface que define el contrato común para todos los combatientes.
 * Define los métodos esenciales que debe implementar cualquier entidad
 * que pueda participar en batalla.
 */
public interface ICombatiente {
    /**
     * @return El nombre del combatiente
     */
    String getName();
    
    /**
     * @return La vida actual del combatiente
     */
    int getHealth();
    
    /**
     * @return La vida máxima del combatiente
     */
    int getMaxHealth();
    
    /**
     * @return El poder de ataque actual del combatiente
     */
    int getAttackPower();
    
    /**
     * Establece la vida del combatiente
     * @param health La nueva cantidad de vida
     */
    void setHealth(int health);
    
    /**
     * Establece el poder de ataque del combatiente
     * @param attackPower El nuevo poder de ataque
     */
    void setAttackPower(int attackPower);
    
    /**
     * Realiza un ataque contra otro combatiente
     * @param target El objetivo del ataque
     */
    void attack(ICombatiente target);
    
    /**
     * Recibe daño y actualiza la vida
     * @param damage La cantidad de daño recibido
     */
    void takeDamage(int damage);
    
    /**
     * @return true si el combatiente está vivo, false si está muerto
     */
    boolean isAlive();
    
    /**
     * Ejecuta el turno del combatiente en la batalla
     * @param batalla La batalla actual
     */
    void takeTurn(Batalla batalla);
    
    /**
     * Retorna un mensaje específico según el tipo de evento
     * @param type El tipo de mensaje ("start", "death", "victory")
     * @return El mensaje apropiado
     */
    String displayMessage(String type);
}