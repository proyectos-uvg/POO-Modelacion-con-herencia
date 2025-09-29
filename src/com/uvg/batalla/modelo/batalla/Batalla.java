package com.uvg.batalla.modelo.batalla;

import com.uvg.batalla.modelo.combatientes.ICombatiente;
import com.uvg.batalla.modelo.combatientes.jugadores.Jugador;
import com.uvg.batalla.modelo.combatientes.enemigos.Enemigo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Clase que gestiona el estado y flujo de una batalla.
 * Controla turnos, registra acciones y determina condiciones de victoria.
 */
public class Batalla {
    private List<Jugador> equipoBueno;
    private List<Enemigo> equipoMalo;
    private List<ICombatiente> todosCombatientes;
    private String turnoActual; // "BUENO" o "MALO"
    private List<String> registroAcciones;
    private boolean batallaActiva;
    private int rondaActual;
    private Set<ICombatiente> personajesActuados;
    
    private static final int MAX_ACCIONES_REGISTRO = 5;
    
    /**
     * Constructor que inicializa una nueva batalla
     */
    public Batalla() {
        this.equipoBueno = new ArrayList<>();
        this.equipoMalo = new ArrayList<>();
        this.todosCombatientes = new ArrayList<>();
        this.registroAcciones = new ArrayList<>();
        this.personajesActuados = new HashSet<>();
        this.batallaActiva = false;
        this.rondaActual = 0;
        this.turnoActual = "BUENO"; // Siempre empiezan los buenos
    }
    
    /**
     * Agrega un jugador al equipo bueno
     * @param jugador El jugador a agregar
     */
    public void agregarJugador(Jugador jugador) {
        if (jugador != null) {
            equipoBueno.add(jugador);
            todosCombatientes.add(jugador);
        }
    }
    
    /**
     * Agrega un enemigo al equipo malo
     * @param enemigo El enemigo a agregar
     */
    public void agregarEnemigo(Enemigo enemigo) {
        if (enemigo != null) {
            equipoMalo.add(enemigo);
            todosCombatientes.add(enemigo);
        }
    }
    
    /**
     * Inicia la batalla y muestra mensajes de inicio
     */
    public void iniciarBatalla() {
        this.batallaActiva = true;
        this.rondaActual = 1;
        this.turnoActual = "BUENO";
        this.personajesActuados.clear();
        
        // Mostrar mensajes de inicio de todos los combatientes
        registrarAccion("=== BATALLA INICIADA ===");
        for (ICombatiente combatiente : todosCombatientes) {
            registrarAccion(combatiente.displayMessage("start"));
        }
        registrarAccion("=== RONDA 1 ===");
    }
    
    /**
     * Prepara el turno del equipo bueno
     */
    public void ejecutarTurnoEquipoBueno() {
        this.turnoActual = "BUENO";
        this.personajesActuados.clear();
    }
    
    /**
     * Prepara el turno del equipo malo
     */
    public void ejecutarTurnoEquipoMalo() {
        this.turnoActual = "MALO";
        this.personajesActuados.clear();
    }
    
    /**
     * Verifica si la batalla ha terminado
     * @return true si algún equipo ha sido completamente eliminado
     */
    public boolean verificarFinBatalla() {
        boolean todosBuenosMuertos = getEquipoBuenoVivo().isEmpty();
        boolean todosMalosMuertos = getEquipoMaloVivo().isEmpty();
        
        if (todosBuenosMuertos || todosMalosMuertos) {
            batallaActiva = false;
            return true;
        }
        
        return false;
    }
    
    /**
     * Determina el ganador de la batalla
     * @return "BUENO", "MALO" o "EMPATE"
     */
    public String getGanador() {
        if (getEquipoBuenoVivo().isEmpty()) {
            return "MALO";
        } else if (getEquipoMaloVivo().isEmpty()) {
            return "BUENO";
        }
        return "EMPATE";
    }
    
    /**
     * Registra una acción en el log de batalla
     * @param accion La acción a registrar
     */
    public void registrarAccion(String accion) {
        if (accion != null && !accion.trim().isEmpty()) {
            registroAcciones.add(accion);
            
            // Mantener solo las últimas acciones
            if (registroAcciones.size() > MAX_ACCIONES_REGISTRO) {
                registroAcciones.remove(0);
            }
        }
    }
    
    /**
     * @return Una copia de las últimas acciones registradas
     */
    public List<String> getUltimasAcciones() {
        return new ArrayList<>(registroAcciones);
    }
    
    /**
     * @return Una copia de la lista completa del equipo bueno
     */
    public List<Jugador> getEquipoBueno() {
        return new ArrayList<>(equipoBueno);
    }
    
    /**
     * @return Una copia de la lista completa del equipo malo
     */
    public List<Enemigo> getEquipoMalo() {
        return new ArrayList<>(equipoMalo);
    }
    
    /**
     * @return Lista de jugadores que están vivos
     */
    public List<Jugador> getEquipoBuenoVivo() {
        List<Jugador> vivos = new ArrayList<>();
        for (Jugador jugador : equipoBueno) {
            if (jugador.isAlive()) {
                vivos.add(jugador);
            }
        }
        return vivos;
    }
    
    /**
     * @return Lista de enemigos que están vivos
     */
    public List<Enemigo> getEquipoMaloVivo() {
        List<Enemigo> vivos = new ArrayList<>();
        for (Enemigo enemigo : equipoMalo) {
            if (enemigo.isAlive()) {
                vivos.add(enemigo);
            }
        }
        return vivos;
    }
    
    /**
     * @return true si la batalla está actualmente en curso
     */
    public boolean isBatallaActiva() {
        return batallaActiva;
    }
    
    /**
     * Termina la batalla y muestra mensajes finales
     */
    public void terminarBatalla() {
        this.batallaActiva = false;
        
        // Mensajes de fin
        String ganador = getGanador();
        registrarAccion("=== BATALLA TERMINADA ===");
        
        if ("BUENO".equals(ganador)) {
            for (Jugador jugador : getEquipoBuenoVivo()) {
                registrarAccion(jugador.displayMessage("victory"));
            }
            for (Enemigo enemigo : equipoMalo) {
                if (!enemigo.isAlive()) {
                    registrarAccion(enemigo.displayMessage("death"));
                }
            }
        } else if ("MALO".equals(ganador)) {
            for (Enemigo enemigo : getEquipoMaloVivo()) {
                registrarAccion(enemigo.displayMessage("victory"));
            }
            for (Jugador jugador : equipoBueno) {
                if (!jugador.isAlive()) {
                    registrarAccion(jugador.displayMessage("death"));
                }
            }
        }
    }
    
    /**
     * @return El turno actual ("BUENO" o "MALO")
     */
    public String getTurnoActual() {
        return turnoActual;
    }
    
    /**
     * Marca un combatiente como que ya actuó en este turno
     * @param combatiente El combatiente que actuó
     */
    public void marcarComoActuado(ICombatiente combatiente) {
        if (combatiente != null) {
            personajesActuados.add(combatiente);
        }
    }
    
    /**
     * Verifica si todos los miembros vivos de un equipo ya actuaron
     * @param equipo "BUENO" o "MALO"
     * @return true si todos los miembros vivos ya actuaron
     */
    public boolean todosDelEquipoActuaron(String equipo) {
        if ("BUENO".equals(equipo)) {
            List<Jugador> vivos = getEquipoBuenoVivo();
            for (Jugador jugador : vivos) {
                if (!personajesActuados.contains(jugador)) {
                    return false;
                }
            }
            return true;
        } else if ("MALO".equals(equipo)) {
            List<Enemigo> vivos = getEquipoMaloVivo();
            for (Enemigo enemigo : vivos) {
                if (!personajesActuados.contains(enemigo)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    /**
     * @return El número de la ronda actual
     */
    public int getRondaActual() {
        return rondaActual;
    }
    
    /**
     * Incrementa el contador de rondas y registra el cambio
     */
    public void incrementarRonda() {
        rondaActual++;
        registrarAccion("=== RONDA " + rondaActual + " ===");
    }
    
    /**
     * @return Una copia de la lista de todos los combatientes
     */
    public List<ICombatiente> getTodosCombatientes() {
        return new ArrayList<>(todosCombatientes);
    }
    
    /**
     * Verifica si un combatiente específico ya actuó en este turno
     * @param combatiente El combatiente a verificar
     * @return true si ya actuó en este turno
     */
    public boolean combatienteYaActuo(ICombatiente combatiente) {
        return personajesActuados.contains(combatiente);
    }
    
    /**
     * Obtiene estadísticas de la batalla actual
     * @return Array con [jugadores vivos, enemigos vivos, ronda actual]
     */
    public int[] getEstadisticasBatalla() {
        return new int[]{
            getEquipoBuenoVivo().size(),
            getEquipoMaloVivo().size(),
            rondaActual
        };
    }
    
    /**
     * Limpia el registro de acciones
     */
    public void limpiarRegistro() {
        registroAcciones.clear();
    }
    
    /**
     * Establece el máximo de acciones en el registro
     * @param max El nuevo máximo de acciones a mantener
     */
    public void setMaxAccionesRegistro(int max) {
        int maxAcciones = Math.max(1, max);
        
        // Si el registro actual es más grande, recortarlo
        if (registroAcciones.size() > maxAcciones) {
            List<String> nuevoRegistro = new ArrayList<>();
            int inicio = registroAcciones.size() - maxAcciones;
            for (int i = inicio; i < registroAcciones.size(); i++) {
                nuevoRegistro.add(registroAcciones.get(i));
            }
            registroAcciones = nuevoRegistro;
        }
    }
}