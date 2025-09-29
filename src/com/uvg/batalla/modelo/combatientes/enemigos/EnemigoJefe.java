package com.uvg.batalla.modelo.combatientes.enemigos;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import java.util.List;

/**
 * Clase abstracta que representa a los enemigos jefe.
 * Los jefes tienen stats mejorados y una habilidad especial adicional que puede afectar múltiples objetivos.
 */
public abstract class EnemigoJefe extends Enemigo {
    protected String habilidadJefe;
    protected int cooldownHabilidadJefe;
    
    /**
     * Constructor para enemigos jefe
     * @param name Nombre del jefe
     * @param health Vida (ya debe venir multiplicada)
     * @param attackPower Ataque (ya debe venir multiplicado)
     * @param tipo Tipo base del enemigo
     * @param habilidadJefe Nombre de la habilidad especial de jefe
     */
    public EnemigoJefe(String name, int health, int attackPower, String tipo, String habilidadJefe) {
        super(name, health, attackPower, tipo + " Jefe");
        this.habilidadJefe = habilidadJefe;
        this.cooldownHabilidadJefe = 0;
    }
    
    /**
     * Habilidad especial adicional de jefes que puede afectar múltiples objetivos
     * @param targets Lista de objetivos para la habilidad
     */
    public abstract void habilidadJefe(List<ICombatiente> targets);
    
    /**
     * @return El nombre de la habilidad especial de jefe
     */
    public String getHabilidadJefe() {
        return habilidadJefe;
    }
    
    /**
     * @return El cooldown restante de la habilidad de jefe
     */
    public int getCooldownHabilidadJefe() {
        return cooldownHabilidadJefe;
    }
    
    /**
     * Establece el cooldown de la habilidad de jefe
     * @param cooldown Número de turnos de cooldown
     */
    public void setCooldownHabilidadJefe(int cooldown) {
        this.cooldownHabilidadJefe = Math.max(0, cooldown);
    }
    
    /**
     * Reduce el cooldown de la habilidad de jefe en 1
     */
    public void reducirCooldownJefe() {
        if (cooldownHabilidadJefe > 0) {
            cooldownHabilidadJefe--;
        }
    }
    
    /**
     * @return true si la habilidad de jefe está disponible (cooldown = 0)
     */
    public boolean habilidadJefeDisponible() {
        return cooldownHabilidadJefe <= 0;
    }
    
    /**
     * Reduce ambos cooldowns al inicio del turno
     */
    @Override
    public void reducirCooldown() {
        super.reducirCooldown();
        reducirCooldownJefe();
    }
}