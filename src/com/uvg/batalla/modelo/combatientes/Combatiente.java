package com.uvg.batalla.modelo.combatientes;

import com.uvg.batalla.modelo.batalla.Batalla;

/**
 * Clase abstracta que implementa el comportamiento común de todos los combatientes.
 * Proporciona la implementación base para operaciones de combate y gestión de estado.
 */
public abstract class Combatiente implements ICombatiente {
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int attackPower;
    protected boolean isAlive;
    
    /**
     * Constructor base para todos los combatientes
     * @param name Nombre del combatiente
     * @param health Vida inicial (también será la vida máxima)
     * @param attackPower Poder de ataque inicial
     */
    public Combatiente(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.attackPower = attackPower;
        this.isAlive = true;
    }
    
    @Override
    public void attack(ICombatiente target) {
        if (target != null && target.isAlive() && this.isAlive()) {
            target.takeDamage(this.attackPower);
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health <= 0) {
            this.health = 0;
            this.isAlive = false;
        }
    }
    
    @Override
    public boolean isAlive() {
        return this.isAlive && this.health > 0;
    }
    
    @Override
    public String displayMessage(String type) {
        switch (type) {
            case "start":
                return getName() + " se prepara para la batalla!";
            case "death":
                return getName() + " ha sido derrotado...";
            case "victory":
                return getName() + " celebra la victoria!";
            default:
                return "";
        }
    }
    
    @Override
    public String getName() { 
        return name; 
    }
    
    @Override
    public int getHealth() { 
        return health; 
    }
    
    @Override
    public int getMaxHealth() { 
        return maxHealth; 
    }
    
    @Override
    public int getAttackPower() { 
        return attackPower; 
    }
    
    @Override
    public void setHealth(int health) {
        this.health = health;
        if (this.health > maxHealth) {
            this.health = maxHealth;
        }
        if (this.health <= 0) {
            this.health = 0;
            this.isAlive = false;
        } else {
            this.isAlive = true;
        }
    }
    
    @Override
    public void setAttackPower(int attackPower) {
        this.attackPower = Math.max(0, attackPower);
    }
    
    @Override
    public String toString() {
        return String.format("%s - HP: %d/%d - ATK: %d", 
                           name, health, maxHealth, attackPower);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Combatiente other = (Combatiente) obj;
        return name.equals(other.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
    
    /**
     * Método abstracto que cada subclase debe implementar
     * Define cómo el combatiente toma su turno en la batalla
     */
    @Override
    public abstract void takeTurn(Batalla batalla);
}