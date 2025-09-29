package com.uvg.batalla.utilidades;

import com.uvg.batalla.modelo.items.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Factory class que genera ítems y configura inventarios iniciales.
 * Maneja la creación de pociones y bombas con cantidades apropiadas.
 */
public class GeneradorItems {
    private Random random;
    
    /**
     * Constructor que inicializa el generador
     */
    public GeneradorItems() {
        this.random = new Random();
    }
    
    /**
     * Genera el inventario inicial típico de un Guerrero
     * Enfocado en supervivencia con pocos ítems
     * @return Lista de ítems para el inventario del guerrero
     */
    public List<Item> generarInventarioGuerrero() {
        List<Item> inventario = new ArrayList<>();
        
        // Guerrero: pocos ítems, enfocado en supervivencia
        inventario.add(crearPocioneVida(2));      // 2 pociones de vida
        inventario.add(crearPocioneAtaque(1));    // 1 poción de ataque
        
        return inventario;
    }
    
    /**
     * Genera el inventario inicial típico de un Explorador
     * Mayor variedad y cantidad de ítems
     * @return Lista de ítems para el inventario del explorador
     */
    public List<Item> generarInventarioExplorador() {
        List<Item> inventario = new ArrayList<>();
        
        // Explorador: muchos ítems, variedad
        inventario.add(crearPocioneVida(3));      // 3 pociones de vida
        inventario.add(crearPocioneAtaque(2));    // 2 pociones de ataque
        inventario.add(crearBombaVida(1));        // 1 bomba de vida
        
        return inventario;
    }
    
    /**
     * Genera un inventario aleatorio con diferentes tipos de ítems
     * @param espacioDisponible El número máximo de ítems que puede tener
     * @return Lista de ítems generados aleatoriamente
     */
    public List<Item> generarInventarioAleatorio(int espacioDisponible) {
        List<Item> inventario = new ArrayList<>();
        
        int itemsCreados = 0;
        int maxItems = Math.min(espacioDisponible, 6); // Máximo 6 ítems diferentes
        
        // Asegurar al menos una poción de vida
        if (itemsCreados < maxItems) {
            inventario.add(crearPocioneVida(random.nextInt(3) + 1)); // 1-3 pociones
            itemsCreados++;
        }
        
        // Posiblemente agregar poción de ataque
        if (itemsCreados < maxItems && random.nextBoolean()) {
            inventario.add(crearPocioneAtaque(random.nextInt(2) + 1)); // 1-2 pociones
            itemsCreados++;
        }
        
        // Posiblemente agregar bomba de vida (menos común)
        if (itemsCreados < maxItems && random.nextInt(100) < 30) { // 30% probabilidad
            inventario.add(crearBombaVida(1)); // Solo 1 bomba
            itemsCreados++;
        }
        
        return inventario;
    }
    
    /**
     * Crea pociones de vida con la cantidad especificada
     * @param cantidad Número de pociones
     * @return Una poción de vida con la cantidad indicada
     */
    public PocionVida crearPocioneVida(int cantidad) {
        return new PocionVida(Math.max(1, cantidad));
    }
    
    /**
     * Crea pociones de ataque con la cantidad especificada
     * @param cantidad Número de pociones
     * @return Una poción de ataque con la cantidad indicada
     */
    public PocionAtaque crearPocioneAtaque(int cantidad) {
        return new PocionAtaque(Math.max(1, cantidad));
    }
    
    /**
     * Crea bombas de vida con la cantidad especificada
     * @param cantidad Número de bombas
     * @return Una bomba de vida con la cantidad indicada
     */
    public BombaVida crearBombaVida(int cantidad) {
        return new BombaVida(Math.max(1, cantidad));
    }
    
    /**
     * Crea una poción de vida con efectos personalizados
     * @param cantidad Cantidad de pociones
     * @param healAmount Puntos de vida que cura
     * @return Poción de vida personalizada
     */
    public PocionVida crearPocionVidaPersonalizada(int cantidad, int healAmount) {
        return new PocionVida(Math.max(1, cantidad), Math.max(1, healAmount));
    }
    
    /**
     * Crea una poción de ataque con efectos personalizados
     * @param cantidad Cantidad de pociones
     * @param attackBoost Puntos de ataque que añade
     * @return Poción de ataque personalizada
     */
    public PocionAtaque crearPocionAtaquePersonalizada(int cantidad, int attackBoost) {
        return new PocionAtaque(Math.max(1, cantidad), Math.max(1, attackBoost));
    }
    
    /**
     * Crea una bomba de vida con efectos personalizados
     * @param cantidad Cantidad de bombas
     * @param healAmount Puntos de vida que cura a cada aliado
     * @return Bomba de vida personalizada
     */
    public BombaVida crearBombaVidaPersonalizada(int cantidad, int healAmount) {
        return new BombaVida(Math.max(1, cantidad), Math.max(1, healAmount));
    }
    
    /**
     * Genera un set básico de ítems para testing
     * @return Lista con un ítem de cada tipo
     */
    public List<Item> generarSetBasico() {
        List<Item> items = new ArrayList<>();
        items.add(crearPocioneVida(1));
        items.add(crearPocioneAtaque(1));
        items.add(crearBombaVida(1));
        return items;
    }
    
    /**
     * Calcula el valor total aproximado de un inventario
     * (útil para balanceo de juego)
     * @param inventario El inventario a evaluar
     * @return Valor numérico aproximado del inventario
     */
    public int calcularValorInventario(List<Item> inventario) {
        int valorTotal = 0;
        
        for (Item item : inventario) {
            if (item instanceof PocionVida) {
                PocionVida pocion = (PocionVida) item;
                valorTotal += pocion.getQuantity() * pocion.getHealAmount();
            } else if (item instanceof PocionAtaque) {
                PocionAtaque pocion = (PocionAtaque) item;
                valorTotal += pocion.getQuantity() * pocion.getAttackBoost() * 2; // Ataque vale más
            } else if (item instanceof BombaVida) {
                BombaVida bomba = (BombaVida) item;
                valorTotal += bomba.getQuantity() * bomba.getHealAmount() * 3; // AoE vale más
            }
        }
        
        return valorTotal;
    }
    
    /**
     * Verifica si un inventario está balanceado (tiene variedad)
     * @param inventario El inventario a verificar
     * @return true si tiene al menos 2 tipos diferentes de ítems
     */
    public boolean inventarioBalanceado(List<Item> inventario) {
        boolean tieneVida = false;
        boolean tieneAtaque = false;
        boolean tieneBomba = false;
        
        for (Item item : inventario) {
            if (item instanceof PocionVida) tieneVida = true;
            else if (item instanceof PocionAtaque) tieneAtaque = true;
            else if (item instanceof BombaVida) tieneBomba = true;
        }
        
        int tiposDistintos = (tieneVida ? 1 : 0) + (tieneAtaque ? 1 : 0) + (tieneBomba ? 1 : 0);
        return tiposDistintos >= 2;
    }
}