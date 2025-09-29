package com.uvg.batalla.modelo.batalla;

/**
 * Clase DTO (Data Transfer Object) que encapsula la configuración de una batalla.
 * Define cuántos personajes de cada tipo participarán y el modo de juego.
 */
public class ConfiguracionBatalla {
    private int cantidadGuerreros;
    private int cantidadExploradores;
    private int cantidadEnemigos;
    private String nombreModo;
    
    /**
     * Constructor que crea una configuración de batalla
     * @param guerreros Número de guerreros en el equipo bueno
     * @param exploradores Número de exploradores en el equipo bueno
     * @param enemigos Número total de enemigos
     * @param modo Nombre del modo de batalla
     */
    public ConfiguracionBatalla(int guerreros, int exploradores, int enemigos, String modo) {
        this.cantidadGuerreros = Math.max(0, guerreros);
        this.cantidadExploradores = Math.max(0, exploradores);
        this.cantidadEnemigos = Math.max(1, enemigos); // Mínimo 1 enemigo
        this.nombreModo = modo != null ? modo : "Personalizado";
    }
    
    /**
     * @return El número de guerreros configurados
     */
    public int getCantidadGuerreros() {
        return cantidadGuerreros;
    }
    
    /**
     * @return El número de exploradores configurados
     */
    public int getCantidadExploradores() {
        return cantidadExploradores;
    }
    
    /**
     * @return El número total de enemigos configurados
     */
    public int getCantidadEnemigos() {
        return cantidadEnemigos;
    }
    
    /**
     * @return El nombre del modo de batalla
     */
    public String getNombreModo() {
        return nombreModo;
    }
    
    /**
     * @return El número total de personajes del equipo bueno
     */
    public int getTotalPersonajesBuenos() {
        return cantidadGuerreros + cantidadExploradores;
    }
    
    /**
     * Verifica si la configuración es válida para una batalla
     * @return true si la configuración permite una batalla válida
     */
    public boolean esConfiguracionValida() {
        return getTotalPersonajesBuenos() > 0 && cantidadEnemigos > 0;
    }
    
    /**
     * Establece el número de guerreros
     * @param cantidadGuerreros Nueva cantidad de guerreros
     */
    public void setCantidadGuerreros(int cantidadGuerreros) {
        this.cantidadGuerreros = Math.max(0, cantidadGuerreros);
    }
    
    /**
     * Establece el número de exploradores
     * @param cantidadExploradores Nueva cantidad de exploradores
     */
    public void setCantidadExploradores(int cantidadExploradores) {
        this.cantidadExploradores = Math.max(0, cantidadExploradores);
    }
    
    /**
     * Establece el número de enemigos
     * @param cantidadEnemigos Nueva cantidad de enemigos
     */
    public void setCantidadEnemigos(int cantidadEnemigos) {
        this.cantidadEnemigos = Math.max(1, cantidadEnemigos);
    }
    
    /**
     * Establece el nombre del modo
     * @param nombreModo Nuevo nombre del modo
     */
    public void setNombreModo(String nombreModo) {
        this.nombreModo = nombreModo != null ? nombreModo : "Personalizado";
    }
    
    @Override
    public String toString() {
        return String.format("Modo: %s | Buenos: %dG + %dE | Enemigos: %d",
                           nombreModo, cantidadGuerreros, cantidadExploradores, cantidadEnemigos);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ConfiguracionBatalla other = (ConfiguracionBatalla) obj;
        return cantidadGuerreros == other.cantidadGuerreros &&
               cantidadExploradores == other.cantidadExploradores &&
               cantidadEnemigos == other.cantidadEnemigos &&
               nombreModo.equals(other.nombreModo);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(cantidadGuerreros, cantidadExploradores, cantidadEnemigos, nombreModo);
    }
}