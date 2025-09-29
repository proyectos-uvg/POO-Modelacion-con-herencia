package com.uvg.batalla.modelo.combatientes.jugadores;

import com.uvg.batalla.modelo.combatientes.Combatiente;
import com.uvg.batalla.modelo.combatientes.ICombatiente;
import com.uvg.batalla.modelo.items.Item;
import com.uvg.batalla.modelo.batalla.Batalla;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase abstracta que representa a los jugadores controlados por el usuario.
 * Gestiona el inventario de ítems y define funcionalidad común para Guerrero y Explorador.
 */
public abstract class Jugador extends Combatiente {
    private List<Item> inventario;
    private int maxItems;
    
    /**
     * Constructor para jugadores
     * @param name Nombre del jugador
     * @param health Vida inicial
     * @param attackPower Poder de ataque inicial
     * @param maxItems Capacidad máxima de ítems en el inventario
     */
    public Jugador(String name, int health, int attackPower, int maxItems) {
        super(name, health, attackPower);
        this.maxItems = maxItems;
        this.inventario = new ArrayList<>();
    }
    
    /**
     * Agrega un ítem al inventario si hay espacio disponible
     * @param item El ítem a agregar
     * @return true si se agregó exitosamente, false si el inventario está lleno
     */
    public boolean addItem(Item item) {
        if (inventario.size() < maxItems) {
            inventario.add(item);
            return true;
        }
        return false;
    }
    
    /**
     * Usa un ítem del inventario en los objetivos especificados
     * @param index Índice del ítem en el inventario
     * @param targets Lista de objetivos para el ítem
     * @return true si el ítem se usó exitosamente
     */
    public boolean useItem(int index, List<ICombatiente> targets) {
        if (index < 0 || index >= inventario.size()) {
            return false;
        }
        
        Item item = inventario.get(index);
        boolean usado = item.use(targets);
        
        if (usado && item.isEmpty()) {
            inventario.remove(index);
        }
        
        return usado;
    }
    
    /**
     * Remueve un ítem del inventario
     * @param index Índice del ítem a remover
     */
    public void removeItem(int index) {
        if (index >= 0 && index < inventario.size()) {
            inventario.remove(index);
        }
    }
    
    /**
     * @return Una copia del inventario actual
     */
    public List<Item> getInventario() {
        return new ArrayList<>(inventario);
    }
    
    /**
     * @return La capacidad máxima del inventario
     */
    public int getMaxItems() {
        return maxItems;
    }
    
    /**
     * @return true si el jugador tiene ítems en su inventario
     */
    public boolean hasItems() {
        return !inventario.isEmpty();
    }
    
    /**
     * Método abstracto que cada tipo de jugador debe implementar
     * Define cómo el jugador toma su turno en la batalla
     */
    @Override
    public abstract void takeTurn(Batalla batalla);
}