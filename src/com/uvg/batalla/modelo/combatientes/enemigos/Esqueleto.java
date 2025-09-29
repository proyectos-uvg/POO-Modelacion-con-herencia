package com.uvg.batalla.modelo.combatientes.enemigos;

import com.uvg.batalla.modelo.combatientes.ICombatiente;

/**
 * Clase concreta que representa a los enemigos tipo Esqueleto.
 * Los Esqueletos tienen una habilidad especial de defensa que reduce el daño recibido.
 */
public class Esqueleto extends Enemigo {
    // Stats por defecto (fallback)
    private static final int HEALTH_DEFAULT = 45;
    private static final int ATTACK_DEFAULT = 12;
    
    // Stats actuales (pueden ser sobrescritos por CSV)
    private static int healthBase = HEALTH_DEFAULT;
    private static int attackBase = ATTACK_DEFAULT;
    
    // Estado de defensa
    private boolean defensaActivada;
    
    /**
     * Constructor que crea un Esqueleto con los stats configurados
     * @param name Nombre del esqueleto
     */
    public Esqueleto(String name) {
        super(name, healthBase, attackBase, "Esqueleto");
        this.defensaActivada = false;
    }
    
    /**
     * Método para actualizar stats desde CSV
     * @param health Vida base
     * @param attack Ataque base
     */
    public static void setStatsFromCSV(int health, int attack) {
        healthBase = health;
        attackBase = attack;
    }
    
    /**
     * Resetea los stats a los valores por defecto
     */
    public static void resetToDefaults() {
        healthBase = HEALTH_DEFAULT;
        attackBase = ATTACK_DEFAULT;
    }
    
    /**
     * @return Los stats base actuales del Esqueleto
     */
    public static int[] getCurrentBaseStats() {
        return new int[]{healthBase, attackBase};
    }
    
    @Override
    public void habilidadEspecial(ICombatiente target) {
        // La habilidad especial del esqueleto es activar defensa, no atacar
        activarDefensa();
    }
    
    /**
     * Activa la defensa ósea: el próximo ataque recibido hará 50% menos daño
     */
    private void activarDefensa() {
        this.defensaActivada = true;
        setCooldownHabilidad(3); // Cooldown de 3 turnos
    }
    
    @Override
    public void takeDamage(int damage) {
        if (defensaActivada) {
            damage = damage / 2; // 50% menos daño
            defensaActivada = false; // Se consume la defensa
        }
        super.takeDamage(damage);
    }
    
    /**
     * @return true si la defensa está actualmente activada
     */
    public boolean isDefensaActivada() {
        return defensaActivada;
    }
    
    /**
     * Establece el estado de la defensa (usado para testing o efectos especiales)
     * @param defensa El nuevo estado de la defensa
     */
    public void setDefensaActivada(boolean defensa) {
        this.defensaActivada = defensa;
    }
    
    @Override
    public String displayMessage(String type) {
        switch (type) {
            case "start":
                return getName() + " el Esqueleto se levanta de su tumba con un crujido siniestro!";
            case "death":
                return getName() + " se desmorona en un montón de huesos polvorientos...";
            case "victory":
                return getName() + " hace un baile macabro de victoria rattling sus huesos!";
            default:
                return "";
        }
    }
}