package com.uvg.batalla.modelo.combatientes.enemigos;

import com.uvg.batalla.modelo.combatientes.ICombatiente;

/**
 * Clase concreta que representa a los enemigos tipo Orco.
 * Los Orcos tienen una habilidad especial "Golpe Brutal" que causa daño aumentado.
 */
public class Orco extends Enemigo {
    // Stats por defecto (fallback)
    private static final int HEALTH_DEFAULT = 60;
    private static final int ATTACK_DEFAULT = 15;
    
    // Stats actuales (pueden ser sobrescritos por CSV)
    private static int healthBase = HEALTH_DEFAULT;
    private static int attackBase = ATTACK_DEFAULT;
    
    /**
     * Constructor que crea un Orco con los stats configurados
     * @param name Nombre del orco
     */
    public Orco(String name) {
        super(name, healthBase, attackBase, "Orco");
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
     * @return Los stats base actuales del Orco
     */
    public static int[] getCurrentBaseStats() {
        return new int[]{healthBase, attackBase};
    }
    
    @Override
    public void habilidadEspecial(ICombatiente target) {
        if (target != null && target.isAlive() && this.isAlive()) {
            golpeBrutal(target);
        }
    }
    
    /**
     * Golpe Brutal: Ataque que causa 1.5x el daño normal
     * @param target El objetivo del golpe brutal
     */
    private void golpeBrutal(ICombatiente target) {
        int danioBrutal = (int)(this.getAttackPower() * 1.5);
        target.takeDamage(danioBrutal);
        setCooldownHabilidad(2); // Cooldown de 2 turnos
    }
    
    /**
     * @return El daño que causaría un golpe brutal
     */
    public int calcularDanioGolpeBrutal() {
        return (int)(this.getAttackPower() * 1.5);
    }
    
    @Override
    public String displayMessage(String type) {
        switch (type) {
            case "start":
                return getName() + " el Orco ruge ferozmente mostrando sus colmillos!";
            case "death":
                return getName() + " cae derrotado con un último gemido gutural...";
            case "victory":
                return getName() + " celebra la victoria con un rugido ensordecedor!";
            default:
                return "";
        }
    }
}