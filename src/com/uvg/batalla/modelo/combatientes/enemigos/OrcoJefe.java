package com.uvg.batalla.modelo.combatientes.enemigos;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import java.util.List;

/**
 * Clase concreta que representa al Jefe Orco.
 * Un Orco con stats mejorados que mantiene el Golpe Brutal y agrega "Rugido de Guerra".
 */
public class OrcoJefe extends EnemigoJefe {
    // Multiplicadores para calcular stats de jefe basados en Orco normal
    private static final double HEALTH_MULTIPLIER = 1.8;
    private static final double ATTACK_MULTIPLIER = 1.5;
    
    // Stats calculados (se actualizan cuando cambian los stats base de Orco)
    private static final int HEALTH_BASE = (int)(60 * HEALTH_MULTIPLIER); // 108
    private static final int ATTACK_BASE = (int)(15 * ATTACK_MULTIPLIER); // 23 (redondeado)
    
    /**
     * Constructor que crea un Orco Jefe con stats mejorados
     * @param name Nombre del orco jefe
     */
    public OrcoJefe(String name) {
        super(name, HEALTH_BASE, ATTACK_BASE, "Orco", "Rugido de Guerra");
    }
    
    /**
     * Calcula los stats de jefe basados en los stats actuales de Orco normal
     * @return Array con [health, attack] calculados
     */
    public static int[] calcularStatsJefe() {
        int[] statsOrcoNormal = Orco.getCurrentBaseStats();
        int healthJefe = (int)(statsOrcoNormal[0] * HEALTH_MULTIPLIER);
        int attackJefe = (int)(statsOrcoNormal[1] * ATTACK_MULTIPLIER);
        return new int[]{healthJefe, attackJefe};
    }
    
    @Override
    public void habilidadEspecial(ICombatiente target) {
        // Mantiene Golpe Brutal de Orco normal
        if (target != null && target.isAlive() && this.isAlive()) {
            golpeBrutal(target);
        }
    }
    
    /**
     * Golpe Brutal heredado de Orco
     * @param target El objetivo del golpe brutal
     */
    private void golpeBrutal(ICombatiente target) {
        int danioBrutal = (int)(this.getAttackPower() * 1.5);
        target.takeDamage(danioBrutal);
        setCooldownHabilidad(2);
    }
    
    @Override
    public void habilidadJefe(List<ICombatiente> targets) {
        rugidoGuerra(targets);
    }
    
    /**
     * Rugido de Guerra: Aumenta el ataque de todos los enemigos aliados
     * @param targets Lista de combatientes (se filtran los enemigos aliados)
     */
    private void rugidoGuerra(List<ICombatiente> targets) {
        if (targets == null) return;
        
        for (ICombatiente target : targets) {
            // Solo afecta a enemigos vivos (excluye jugadores)
            if (target instanceof Enemigo && target.isAlive() && target != this) {
                int ataqueActual = target.getAttackPower();
                target.setAttackPower(ataqueActual + 5);
            }
        }
        setCooldownHabilidadJefe(4); // Cooldown de 4 turnos
    }
    
    /**
     * @return El daño que causaría un golpe brutal
     */
    public int calcularDanioGolpeBrutal() {
        return (int)(this.getAttackPower() * 1.5);
    }
    
    /**
     * @return El boost de ataque que da el rugido de guerra
     */
    public int getBoostRugidoGuerra() {
        return 5;
    }
    
    @Override
    public String displayMessage(String type) {
        switch (type) {
            case "start":
                return getName() + " el Jefe Orco entra rugiendo al combate con una presencia imponente!";
            case "death":
                return getName() + " ha sido vencido... su rugido final resuena en el campo de batalla!";
            case "victory":
                return getName() + " alza su hacha de guerra victoriosamente al cielo!";
            default:
                return "";
        }
    }
}