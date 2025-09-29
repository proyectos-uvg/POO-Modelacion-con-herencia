package com.uvg.batalla.modelo.combatientes.enemigos;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import java.util.List;

/**
 * Clase concreta que representa al Jefe Esqueleto.
 * Un Esqueleto con stats mejorados que mantiene la defensa ósea y agrega "Maldición".
 */
public class EsqueletoJefe extends EnemigoJefe {
    // Multiplicadores para calcular stats de jefe basados en Esqueleto normal
    private static final double HEALTH_MULTIPLIER = 1.6;
    private static final double ATTACK_MULTIPLIER = 1.4;
    
    // Stats calculados (se actualizan cuando cambian los stats base de Esqueleto)
    private static final int HEALTH_BASE = (int)(45 * HEALTH_MULTIPLIER); // 72
    private static final int ATTACK_BASE = (int)(12 * ATTACK_MULTIPLIER); // 17 (redondeado)
    
    // Estado de defensa heredado
    private boolean defensaActivada;
    
    /**
     * Constructor que crea un Esqueleto Jefe con stats mejorados
     * @param name Nombre del esqueleto jefe
     */
    public EsqueletoJefe(String name) {
        super(name, HEALTH_BASE, ATTACK_BASE, "Esqueleto", "Maldición");
        this.defensaActivada = false;
    }
    
    /**
     * Calcula los stats de jefe basados en los stats actuales de Esqueleto normal
     * @return Array con [health, attack] calculados
     */
    public static int[] calcularStatsJefe() {
        int[] statsEsqueletoNormal = Esqueleto.getCurrentBaseStats();
        int healthJefe = (int)(statsEsqueletoNormal[0] * HEALTH_MULTIPLIER);
        int attackJefe = (int)(statsEsqueletoNormal[1] * ATTACK_MULTIPLIER);
        return new int[]{healthJefe, attackJefe};
    }
    
    @Override
    public void habilidadEspecial(ICombatiente target) {
        // Mantiene habilidad de defensa del Esqueleto normal
        activarDefensa();
    }
    
    /**
     * Activa la defensa ósea heredada del Esqueleto
     */
    private void activarDefensa() {
        this.defensaActivada = true;
        setCooldownHabilidad(3);
    }
    
    @Override
    public void takeDamage(int damage) {
        if (defensaActivada) {
            damage = damage / 2; // 50% menos daño
            defensaActivada = false; // Se consume la defensa
        }
        super.takeDamage(damage);
    }
    
    @Override
    public void habilidadJefe(List<ICombatiente> targets) {
        // Maldición: reduce ataque de UN jugador por varios turnos
        if (targets != null && !targets.isEmpty()) {
            // Buscar el primer jugador vivo en la lista
            ICombatiente target = null;
            for (ICombatiente combatiente : targets) {
                if (combatiente.isAlive() && !(combatiente instanceof Enemigo)) {
                    target = combatiente;
                    break;
                }
            }
            
            if (target != null) {
                maldicion(target);
            }
        }
    }
    
    /**
     * Maldición: Reduce el ataque del objetivo en un 30%
     * @param target El objetivo de la maldición
     */
    private void maldicion(ICombatiente target) {
        int ataqueActual = target.getAttackPower();
        int reduccion = (int)(ataqueActual * 0.3); // Reduce 30%
        int nuevoAtaque = Math.max(1, ataqueActual - reduccion); // Mínimo 1 de ataque
        target.setAttackPower(nuevoAtaque);
        setCooldownHabilidadJefe(5); // Cooldown de 5 turnos
    }
    
    /**
     * @return true si la defensa está actualmente activada
     */
    public boolean isDefensaActivada() {
        return defensaActivada;
    }
    
    /**
     * Establece el estado de la defensa
     * @param defensa El nuevo estado de la defensa
     */
    public void setDefensaActivada(boolean defensa) {
        this.defensaActivada = defensa;
    }
    
    /**
     * @return El porcentaje de reducción de ataque de la maldición
     */
    public double getPorcentajeMaldicion() {
        return 0.3;
    }
    
    @Override
    public String displayMessage(String type) {
        switch (type) {
            case "start":
                return getName() + " el Esqueleto Jefe emerge con energía necromántica oscura!";
            case "death":
                return getName() + " se desintegra en polvo maldito, liberando un susurro final...";
            case "victory":
                return getName() + " emite una risa siniestra que resuena desde ultratumba!";
            default:
                return "";
        }
    }
}