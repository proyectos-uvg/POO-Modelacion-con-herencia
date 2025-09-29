package com.uvg.batalla.modelo.combatientes.enemigos;

import com.uvg.batalla.modelo.combatientes.Combatiente;
import com.uvg.batalla.modelo.combatientes.ICombatiente;
import com.uvg.batalla.modelo.batalla.Batalla;

/**
 * Clase abstracta que representa a los enemigos en el juego.
 * Define funcionalidad común y habilidades especiales para todos los tipos de enemigos.
 */
public abstract class Enemigo extends Combatiente {
    protected String tipoEnemigo;
    protected int cooldownHabilidad;
    
    /**
     * Constructor para enemigos
     * @param name Nombre del enemigo
     * @param health Vida inicial
     * @param attackPower Poder de ataque
     * @param tipo Tipo de enemigo (Orco, Esqueleto, etc.)
     */
    public Enemigo(String name, int health, int attackPower, String tipo) {
        super(name, health, attackPower);
        this.tipoEnemigo = tipo;
        this.cooldownHabilidad = 0;
    }
    
    /**
     * Habilidad especial única de cada tipo de enemigo
     * @param target El objetivo de la habilidad especial
     */
    public abstract void habilidadEspecial(ICombatiente target);
    
    /**
     * @return El tipo de enemigo
     */
    public String getTipoEnemigo() {
        return tipoEnemigo;
    }
    
    /**
     * @return El cooldown restante de la habilidad especial
     */
    public int getCooldownHabilidad() {
        return cooldownHabilidad;
    }
    
    /**
     * Establece el cooldown de la habilidad especial
     * @param cooldown Número de turnos de cooldown
     */
    public void setCooldownHabilidad(int cooldown) {
        this.cooldownHabilidad = Math.max(0, cooldown);
    }
    
    /**
     * Reduce el cooldown en 1 (llamado al inicio de cada turno)
     */
    public void reducirCooldown() {
        if (cooldownHabilidad > 0) {
            cooldownHabilidad--;
        }
    }
    
    /**
     * @return true si la habilidad especial está disponible (cooldown = 0)
     */
    public boolean habilidadDisponible() {
        return cooldownHabilidad <= 0;
    }
    
    @Override
    public void takeTurn(Batalla batalla) {
        // Por defecto los enemigos no ejecutan turno automáticamente
        // El controlador maneja las acciones de los enemigos
        // Este método existe para cumplir el contrato de ICombatiente
    }
}