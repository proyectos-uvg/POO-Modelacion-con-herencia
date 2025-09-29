package com.uvg.batalla.utilidades;

import com.uvg.batalla.modelo.combatientes.enemigos.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Factory class que genera enemigos aleatorios para las batallas.
 * Maneja la creación de Orcos, Esqueletos y sus versiones jefe.
 */
public class GeneradorEnemigos {
    private Random random;
    private String[] tiposDisponibles;
    private String[] nombresOrco;
    private String[] nombresEsqueleto;
    
    /**
     * Constructor que inicializa el generador con tipos y nombres predefinidos
     */
    public GeneradorEnemigos() {
        this.random = new Random();
        this.tiposDisponibles = new String[]{"Orco", "Esqueleto"};
        this.nombresOrco = new String[]{"Grokk", "Uruk", "Thrak", "Grommash", "Durotan", "Garrosh", "Thrall"};
        this.nombresEsqueleto = new String[]{"Bones", "Rattle", "Grim", "Muerte", "Shadow", "Huesos", "Sombra"};
    }
    
    /**
     * Genera una lista de enemigos aleatorios
     * @param cantidad Número de enemigos a generar
     * @return Lista de enemigos generados
     */
    public List<Enemigo> generarEnemigosAleatorios(int cantidad) {
        List<Enemigo> enemigos = new ArrayList<>();
        
        for (int i = 0; i < cantidad; i++) {
            String tipo = seleccionarTipoAleatorio();
            boolean esJefe = decidirSiEsJefe();
            String nombre = generarNombreAleatorio(tipo);
            
            Enemigo enemigo = crearEnemigo(tipo, esJefe, nombre);
            enemigos.add(enemigo);
        }
        
        return enemigos;
    }
    
    /**
     * Crea un enemigo específico del tipo indicado
     * @param tipo El tipo de enemigo ("Orco" o "Esqueleto")
     * @param esJefe Si debe ser un jefe o no
     * @param nombre El nombre del enemigo
     * @return El enemigo creado
     */
    public Enemigo crearEnemigo(String tipo, boolean esJefe, String nombre) {
        if (esJefe) {
            switch (tipo) {
                case "Orco":
                    return crearOrcoJefe(nombre);
                case "Esqueleto":
                    return crearEsqueletoJefe(nombre);
                default:
                    return crearOrco(nombre);
            }
        } else {
            switch (tipo) {
                case "Orco":
                    return crearOrco(nombre);
                case "Esqueleto":
                    return crearEsqueleto(nombre);
                default:
                    return crearOrco(nombre);
            }
        }
    }
    
    /**
     * Crea un Orco normal
     * @param nombre Nombre del orco
     * @return El orco creado
     */
    public Orco crearOrco(String nombre) {
        return new Orco(nombre);
    }
    
    /**
     * Crea un Esqueleto normal
     * @param nombre Nombre del esqueleto
     * @return El esqueleto creado
     */
    public Esqueleto crearEsqueleto(String nombre) {
        return new Esqueleto(nombre);
    }
    
    /**
     * Crea un Orco Jefe
     * @param nombre Nombre del orco jefe
     * @return El orco jefe creado
     */
    public OrcoJefe crearOrcoJefe(String nombre) {
        return new OrcoJefe(nombre);
    }
    
    /**
     * Crea un Esqueleto Jefe
     * @param nombre Nombre del esqueleto jefe
     * @return El esqueleto jefe creado
     */
    public EsqueletoJefe crearEsqueletoJefe(String nombre) {
        return new EsqueletoJefe(nombre);
    }
    
    /**
     * Selecciona un tipo de enemigo aleatoriamente
     * @return "Orco" o "Esqueleto"
     */
    private String seleccionarTipoAleatorio() {
        int index = random.nextInt(tiposDisponibles.length);
        return tiposDisponibles[index];
    }
    
    /**
     * Decide aleatoriamente si un enemigo debe ser jefe
     * @return true si debe ser jefe (25% probabilidad)
     */
    private boolean decidirSiEsJefe() {
        return random.nextInt(100) < 25; // 25% probabilidad de que sea jefe
    }
    
    /**
     * Genera un nombre aleatorio según el tipo de enemigo
     * @param tipo El tipo de enemigo
     * @return Un nombre aleatorio apropiado
     */
    private String generarNombreAleatorio(String tipo) {
        String[] nombres = tipo.equals("Orco") ? nombresOrco : nombresEsqueleto;
        int index = random.nextInt(nombres.length);
        return nombres[index];
    }
    
    /**
     * Configura la probabilidad de que aparezcan jefes
     * @param probabilidad Probabilidad entre 0 y 100
     */
    public void setProbabilidadJefe(int probabilidad) {
        // Se implementaría con un campo instance si fuera necesario
        // Por simplicidad, mantenemos el 25% fijo
    }
    
    /**
     * Agrega un nuevo tipo de enemigo disponible
     * @param tipo El nuevo tipo de enemigo
     */
    public void agregarTipoEnemigo(String tipo) {
        if (tipo != null && !tipo.trim().isEmpty()) {
            String[] nuevosTipos = new String[tiposDisponibles.length + 1];
            System.arraycopy(tiposDisponibles, 0, nuevosTipos, 0, tiposDisponibles.length);
            nuevosTipos[tiposDisponibles.length] = tipo;
            tiposDisponibles = nuevosTipos;
        }
    }
    
    /**
     * Agrega nombres disponibles para un tipo específico
     * @param tipo El tipo de enemigo ("Orco" o "Esqueleto")
     * @param nuevosNombres Array de nuevos nombres
     */
    public void agregarNombres(String tipo, String[] nuevosNombres) {
        if (nuevosNombres == null || nuevosNombres.length == 0) return;
        
        if ("Orco".equals(tipo)) {
            String[] nombresExpandidos = new String[nombresOrco.length + nuevosNombres.length];
            System.arraycopy(nombresOrco, 0, nombresExpandidos, 0, nombresOrco.length);
            System.arraycopy(nuevosNombres, 0, nombresExpandidos, nombresOrco.length, nuevosNombres.length);
            nombresOrco = nombresExpandidos;
        } else if ("Esqueleto".equals(tipo)) {
            String[] nombresExpandidos = new String[nombresEsqueleto.length + nuevosNombres.length];
            System.arraycopy(nombresEsqueleto, 0, nombresExpandidos, 0, nombresEsqueleto.length);
            System.arraycopy(nuevosNombres, 0, nombresExpandidos, nombresEsqueleto.length, nuevosNombres.length);
            nombresEsqueleto = nombresExpandidos;
        }
    }
    
    /**
     * @return Los tipos de enemigos disponibles
     */
    public String[] getTiposDisponibles() {
        return tiposDisponibles.clone();
    }
}