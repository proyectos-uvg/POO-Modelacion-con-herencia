package com.uvg.batalla.modelo.items;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import java.util.List;

/**
 * Clase abstracta que representa todos los ítems utilizables en el juego.
 * Define la estructura común para pociones, bombas y otros consumibles.
 */
public abstract class Item {
    protected String name;
    protected String description;
    protected int quantity;
    
    /**
     * Constructor base para todos los ítems
     * @param name Nombre del ítem
     * @param description Descripción de lo que hace el ítem
     * @param quantity Cantidad inicial de este ítem
     */
    public Item(String name, String description, int quantity) {
        this.name = name;
        this.description = description;
        this.quantity = Math.max(0, quantity);
    }
    
    /**
     * Método abstracto que cada ítem debe implementar
     * Define cómo el ítem afecta a los objetivos especificados
     * @param targets Lista de combatientes que pueden ser afectados por el ítem
     * @return true si el ítem se usó exitosamente, false si falló
     */
    public abstract boolean use(List<ICombatiente> targets);
    
    /**
     * @return El nombre del ítem
     */
    public String getName() {
        return name;
    }
    
    /**
     * @return La descripción del ítem
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * @return La cantidad restante del ítem
     */
    public int getQuantity() {
        return quantity;
    }
    
    /**
     * Reduce la cantidad del ítem en 1
     */
    public void decreaseQuantity() {
        if (quantity > 0) {
            quantity--;
        }
    }
    
    /**
     * @return true si el ítem se ha agotado (cantidad = 0)
     */
    public boolean isEmpty() {
        return quantity <= 0;
    }
    
    /**
     * Establece la cantidad del ítem
     * @param quantity Nueva cantidad (no puede ser menor a 0)
     */
    public void setQuantity(int quantity) {
        this.quantity = Math.max(0, quantity);
    }
    
    @Override
    public String toString() {
        return String.format("%s x%d - %s", name, quantity, description);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Item other = (Item) obj;
        return name.equals(other.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}