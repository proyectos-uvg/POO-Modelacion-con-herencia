package com.uvg.batalla.controlador;

import com.uvg.batalla.modelo.ModeloJuego;
import com.uvg.batalla.modelo.batalla.Batalla;
import com.uvg.batalla.modelo.batalla.ConfiguracionBatalla;
import com.uvg.batalla.modelo.combatientes.ICombatiente;
import com.uvg.batalla.modelo.combatientes.jugadores.*;
import com.uvg.batalla.modelo.combatientes.enemigos.*;
import com.uvg.batalla.modelo.items.Item;
import com.uvg.batalla.utilidades.*;
import com.uvg.batalla.vista.VistaJuego;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Controlador principal del patrón MVC.
 * Coordina la Vista y el Modelo, maneja la lógica de negocio y el flujo del juego.
 */
public class ControladorJuego {
    private VistaJuego vista;
    private ModeloJuego modelo;
    private Batalla batallaActual;
    private ConfiguradorModos configuradorModos;
    private GeneradorEnemigos generadorEnemigos;
    private GeneradorItems generadorItems;
    private CargadorCSV cargadorCSV;
    
    /**
     * Constructor que inicializa todos los componentes del controlador
     */
    public ControladorJuego() {
        this.modelo = new ModeloJuego();
        this.vista = new VistaJuego(this);
        this.configuradorModos = new ConfiguradorModos(vista);
        this.generadorEnemigos = new GeneradorEnemigos();
        this.generadorItems = new GeneradorItems();
        this.cargadorCSV = new CargadorCSV();
        this.batallaActual = null;
    }
    
    /**
     * Inicia el juego inicializando la vista y mostrando el menú principal
     */
    public void iniciarJuego() {
        vista.inicializarInterfaz();
        vista.mostrarMenuPrincipal();
    }
    
    /**
     * Muestra el menú de selección de modos de batalla
     */
    public void mostrarMenuModos() {
        vista.mostrarMenuModos();
    }
    
    /**
     * Crea y configura una nueva batalla según la configuración especificada
     * @param config La configuración de batalla a usar
     */
    public void crearNuevaBatalla(ConfiguracionBatalla config) {
        batallaActual = new Batalla();
        
        // Crear equipo bueno
        List<Jugador> equipoBueno = crearEquipoBueno(config);
        for (Jugador jugador : equipoBueno) {
            batallaActual.agregarJugador(jugador);
        }
        
        // Crear equipo malo
        List<Enemigo> equipoMalo = crearEquipoMalo(config);
        for (Enemigo enemigo : equipoMalo) {
            batallaActual.agregarEnemigo(enemigo);
        }
        
        // Registrar configuración en modelo
        modelo.setConfiguracion("ultimaConfiguracion", config);
        
        // Iniciar batalla
        batallaActual.iniciarBatalla();
        actualizarVista();
        
        // Comenzar primer turno
        iniciarTurnoEquipoBueno();
    }
    
    /**
     * Crea el equipo de jugadores según la configuración
     * @param config La configuración de batalla
     * @return Lista de jugadores creados
     */
    private List<Jugador> crearEquipoBueno(ConfiguracionBatalla config) {
        List<Jugador> equipo = new ArrayList<>();
        
        // Crear guerreros
        for (int i = 1; i <= config.getCantidadGuerreros(); i++) {
            Guerrero guerrero = new Guerrero("Guerrero " + i);
            
            // Agregar ítems iniciales
            List<Item> items = generadorItems.generarInventarioGuerrero();
            for (Item item : items) {
                guerrero.addItem(item);
            }
            
            equipo.add(guerrero);
        }
        
        // Crear exploradores
        for (int i = 1; i <= config.getCantidadExploradores(); i++) {
            Explorador explorador = new Explorador("Explorador " + i);
            
            // Agregar ítems iniciales
            List<Item> items = generadorItems.generarInventarioExplorador();
            for (Item item : items) {
                explorador.addItem(item);
            }
            
            equipo.add(explorador);
        }
        
        return equipo;
    }
    
    /**
     * Crea el equipo de enemigos según la configuración
     * @param config La configuración de batalla
     * @return Lista de enemigos creados
     */
    private List<Enemigo> crearEquipoMalo(ConfiguracionBatalla config) {
        return generadorEnemigos.generarEnemigosAleatorios(config.getCantidadEnemigos());
    }
    
    /**
     * Inicia el turno del equipo bueno
     */
    public void iniciarTurnoEquipoBueno() {
        if (batallaActual == null || !batallaActual.isBatallaActiva()) {
            return;
        }
        
        batallaActual.ejecutarTurnoEquipoBueno();
        actualizarVista();
        vista.mostrarMensaje("--- TURNO DEL EQUIPO BUENO ---");
        
        // Mostrar personajes pendientes
        mostrarPersonajesPendientes("BUENO");
    }
    
    /**
     * Inicia el turno del equipo malo
     */
    public void iniciarTurnoEquipoMalo() {
        if (batallaActual == null || !batallaActual.isBatallaActiva()) {
            return;
        }
        
        batallaActual.ejecutarTurnoEquipoMalo();
        actualizarVista();
        vista.mostrarMensaje("--- TURNO DEL EQUIPO MALO ---");
        
        // Mostrar enemigos pendientes
        mostrarPersonajesPendientes("MALO");
    }
    
    /**
     * Muestra el siguiente personaje que debe actuar o cambia de turno
     * @param equipo "BUENO" o "MALO"
     */
    private void mostrarPersonajesPendientes(String equipo) {
        if ("BUENO".equals(equipo)) {
            List<Jugador> vivos = batallaActual.getEquipoBuenoVivo();
            List<Jugador> pendientes = new ArrayList<>();
            
            for (Jugador jugador : vivos) {
                if (!batallaActual.combatienteYaActuo(jugador)) {
                    pendientes.add(jugador);
                }
            }
            
            if (!pendientes.isEmpty()) {
                vista.mostrarAccionesPersonaje(pendientes.get(0));
            } else {
                finalizarTurnoEquipo("BUENO");
            }
        } else {
            List<Enemigo> vivos = batallaActual.getEquipoMaloVivo();
            List<Enemigo> pendientes = new ArrayList<>();
            
            for (Enemigo enemigo : vivos) {
                if (!batallaActual.combatienteYaActuo(enemigo)) {
                    pendientes.add(enemigo);
                }
            }
            
            if (!pendientes.isEmpty()) {
                vista.mostrarAccionesPersonaje(pendientes.get(0));
            } else {
                finalizarTurnoEquipo("MALO");
            }
        }
    }
    
    /**
     * Procesa una acción realizada por un jugador
     * @param accion El tipo de acción realizada
     * @param activo El combatiente que realiza la acción
     * @param parametros Parámetros adicionales de la acción
     */
    public void procesarAccionJugador(String accion, ICombatiente activo, Object[] parametros) {
        if (batallaActual == null || !batallaActual.isBatallaActiva()) {
            return;
        }
        
        switch (accion) {
            case "ATACAR":
                ICombatiente objetivo = (ICombatiente) parametros[0];
                int danioOriginal = objetivo.getHealth();
                activo.attack(objetivo);
                int danioRealizado = danioOriginal - objetivo.getHealth();
                
                // Actualizar estadísticas
                modelo.actualizarEstadisticas("danioTotalCausado", danioRealizado);
                if (!objetivo.isAlive()) {
                    modelo.actualizarEstadisticas("enemigosderrotados", 1);
                }
                
                batallaActual.registrarAccion(activo.getName() + " atacó a " + objetivo.getName() + 
                                            " causando " + danioRealizado + " de daño");
                break;
                
            case "USAR_ITEM":
                if (activo instanceof Jugador) {
                    Jugador jugador = (Jugador) activo;
                    int indexItem = (Integer) parametros[0];
                    @SuppressWarnings("unchecked")
                    List<ICombatiente> objetivos = (List<ICombatiente>) parametros[1];
                    
                    List<Item> inventario = jugador.getInventario();
                    if (indexItem >= 0 && indexItem < inventario.size()) {
                        Item itemUsado = inventario.get(indexItem);
                        boolean exito = jugador.useItem(indexItem, objetivos);
                        
                        if (exito) {
                            modelo.actualizarEstadisticas("itemsUsados", 1);
                            batallaActual.registrarAccion(jugador.getName() + " usó " + itemUsado.getName());
                        } else {
                            batallaActual.registrarAccion(jugador.getName() + " no pudo usar " + itemUsado.getName());
                        }
                    }
                }
                break;
                
            case "PASAR":
                batallaActual.registrarAccion(activo.getName() + " pasó su turno");
                break;
                
            case "HUIR":
                batallaActual.terminarBatalla();
                modelo.agregarResultadoBatalla("Huida de la batalla");
                vista.mostrarResultadoBatalla("Has huido de la batalla");
                vista.mostrarMenuPrincipal();
                return;
        }
        
        // Marcar como actuado
        batallaActual.marcarComoActuado(activo);
        
        // Verificar fin de batalla
        if (batallaActual.verificarFinBatalla()) {
            finalizarBatalla();
            return;
        }
        
        // Continuar con siguiente personaje o cambiar turno
        if (batallaActual.todosDelEquipoActuaron("BUENO")) {
            finalizarTurnoEquipo("BUENO");
        } else {
            mostrarPersonajesPendientes("BUENO");
        }
    }
    
    /**
     * Procesa una acción realizada por un enemigo
     * @param accion El tipo de acción realizada
     * @param activo El combatiente que realiza la acción
     * @param parametros Parámetros adicionales de la acción
     */
    public void procesarAccionEnemigo(String accion, ICombatiente activo, Object[] parametros) {
        if (batallaActual == null || !batallaActual.isBatallaActiva()) {
            return;
        }
        
        switch (accion) {
            case "ATACAR":
                ICombatiente objetivo = (ICombatiente) parametros[0];
                int danioOriginal = objetivo.getHealth();
                activo.attack(objetivo);
                int danioRealizado = danioOriginal - objetivo.getHealth();
                
                // Actualizar estadísticas
                modelo.actualizarEstadisticas("danioTotalRecibido", danioRealizado);
                
                batallaActual.registrarAccion(activo.getName() + " atacó a " + objetivo.getName() + 
                                            " causando " + danioRealizado + " de daño");
                break;
                
            case "HABILIDAD_ESPECIAL":
                if (activo instanceof Enemigo) {
                    Enemigo enemigo = (Enemigo) activo;
                    ICombatiente target = (ICombatiente) parametros[0];
                    
                    if (enemigo.habilidadDisponible()) {
                        enemigo.habilidadEspecial(target);
                        modelo.actualizarEstadisticas("habilidadesEspecialesUsadas", 1);
                        batallaActual.registrarAccion(activo.getName() + " usó habilidad especial");
                    } else {
                        batallaActual.registrarAccion(activo.getName() + " no puede usar habilidad especial (cooldown)");
                    }
                }
                break;
                
            case "HABILIDAD_JEFE":
                if (activo instanceof EnemigoJefe) {
                    EnemigoJefe jefe = (EnemigoJefe) activo;
                    @SuppressWarnings("unchecked")
                    List<ICombatiente> targets = (List<ICombatiente>) parametros[0];
                    
                    if (jefe.habilidadJefeDisponible()) {
                        jefe.habilidadJefe(targets);
                        modelo.actualizarEstadisticas("habilidadesEspecialesUsadas", 1);
                        batallaActual.registrarAccion(activo.getName() + " usó " + jefe.getHabilidadJefe());
                    } else {
                        batallaActual.registrarAccion(activo.getName() + " no puede usar " + jefe.getHabilidadJefe() + " (cooldown)");
                    }
                }
                break;
                
            case "PASAR":
                batallaActual.registrarAccion(activo.getName() + " pasó su turno");
                break;
        }
        
        // Marcar como actuado
        batallaActual.marcarComoActuado(activo);
        
        // Verificar fin de batalla
        if (batallaActual.verificarFinBatalla()) {
            finalizarBatalla();
            return;
        }
        
        // Continuar con siguiente enemigo o cambiar turno
        if (batallaActual.todosDelEquipoActuaron("MALO")) {
            finalizarTurnoEquipo("MALO");
        } else {
            mostrarPersonajesPendientes("MALO");
        }
    }
    
    /**
     * Finaliza el turno de un equipo y pasa al siguiente
     * @param equipo El equipo que terminó su turno
     */
    private void finalizarTurnoEquipo(String equipo) {
        if ("BUENO".equals(equipo)) {
            // Turno bueno terminó, pasa a turno malo
            iniciarTurnoEquipoMalo();
        } else {
            // Turno malo terminó, incrementar ronda y volver a turno bueno
            batallaActual.incrementarRonda();
            iniciarTurnoEquipoBueno();
        }
    }
    
    /**
     * Finaliza la batalla y actualiza estadísticas
     */
    private void finalizarBatalla() {
        batallaActual.terminarBatalla();
        String ganador = batallaActual.getGanador();
        
        String mensaje;
        if ("BUENO".equals(ganador)) {
            mensaje = "¡VICTORIA! Has derrotado a todos los enemigos!";
            modelo.actualizarEstadisticas("batallasGanadas", 1);
        } else {
            mensaje = "DERROTA... Tu equipo ha sido eliminado.";
            modelo.actualizarEstadisticas("batallasPerdidas", 1);
        }
        
        modelo.agregarResultadoBatalla(mensaje);
        vista.mostrarResultadoBatalla(mensaje);
        vista.mostrarMenuPrincipal();
    }
    
    /**
     * Actualiza la vista con el estado actual de la batalla
     */
    public void actualizarVista() {
        if (batallaActual != null) {
            vista.mostrarEstadoBatalla(batallaActual);
            vista.actualizarRegistroAcciones(batallaActual.getUltimasAcciones());
        }
    }
    
    /**
     * Carga configuración desde archivos CSV
     * @param archivoJugadores Archivo CSV con configuración de jugadores
     * @param archivoEnemigos Archivo CSV con configuración de enemigos
     */
    public void cargarConfiguracion(String archivoJugadores, String archivoEnemigos) {
        boolean exitoJugadores = false;
        boolean exitoEnemigos = false;
        
        // Cargar configuración de jugadores
        if (archivoJugadores != null && cargadorCSV.validarArchivo(archivoJugadores)) {
            Map<String, Map<String, Object>> configJugadores = 
                cargadorCSV.cargarConfiguracionJugadores(archivoJugadores);
            
            if (configJugadores.containsKey("Guerrero")) {
                Map<String, Object> stats = configJugadores.get("Guerrero");
                Guerrero.setStatsFromCSV(
                    (Integer) stats.get("health"),
                    (Integer) stats.get("attack"),
                    (Integer) stats.get("maxItems")
                );
                exitoJugadores = true;
            }
            
            if (configJugadores.containsKey("Explorador")) {
                Map<String, Object> stats = configJugadores.get("Explorador");
                Explorador.setStatsFromCSV(
                    (Integer) stats.get("health"),
                    (Integer) stats.get("attack"),
                    (Integer) stats.get("maxItems")
                );
                exitoJugadores = true;
            }
            
            modelo.setRutaConfiguracionCSV("jugadores", archivoJugadores);
        }
        
        // Cargar configuración de enemigos
        if (archivoEnemigos != null && cargadorCSV.validarArchivo(archivoEnemigos)) {
            Map<String, Map<String, Object>> configEnemigos = 
                cargadorCSV.cargarConfiguracionEnemigos(archivoEnemigos);
            
            if (configEnemigos.containsKey("Orco")) {
                Map<String, Object> stats = configEnemigos.get("Orco");
                Orco.setStatsFromCSV(
                    (Integer) stats.get("health"),
                    (Integer) stats.get("attack")
                );
                exitoEnemigos = true;
            }
            
            if (configEnemigos.containsKey("Esqueleto")) {
                Map<String, Object> stats = configEnemigos.get("Esqueleto");
                Esqueleto.setStatsFromCSV(
                    (Integer) stats.get("health"),
                    (Integer) stats.get("attack")
                );
                exitoEnemigos = true;
            }
            
            modelo.setRutaConfiguracionCSV("enemigos", archivoEnemigos);
        }
        
        // Mostrar resultado
        if (exitoJugadores && exitoEnemigos) {
            vista.mostrarMensaje("Configuración cargada exitosamente desde ambos archivos CSV");
        } else if (exitoJugadores) {
            vista.mostrarMensaje("Configuración de jugadores cargada desde CSV");
        } else if (exitoEnemigos) {
            vista.mostrarMensaje("Configuración de enemigos cargada desde CSV");
        } else {
            vista.mostrarMensaje("No se pudo cargar la configuración CSV");
        }
    }
    
    /**
     * Carga solo configuración de jugadores desde CSV
     * @param archivo Archivo CSV con configuración de jugadores
     */
    public void cargarConfiguracionJugadores(String archivo) {
        cargarConfiguracion(archivo, null);
    }
    
    /**
     * Carga solo configuración de enemigos desde CSV
     * @param archivo Archivo CSV con configuración de enemigos
     */
    public void cargarConfiguracionEnemigos(String archivo) {
        cargarConfiguracion(null, archivo);
    }
    
    /**
     * Resetea todas las configuraciones a valores por defecto
     */
    public void resetearConfiguraciones() {
        Guerrero.resetToDefaults();
        Explorador.resetToDefaults();
        Orco.resetToDefaults();
        Esqueleto.resetToDefaults();
        
        modelo.getEstadisticas().clear();
        modelo.limpiarHistorial();
        
        vista.mostrarMensaje("Configuraciones reseteadas a valores por defecto");
    }
    
    /**
     * Sale del juego de forma segura
     */
    public void salirJuego() {
        vista.mostrarMensaje("¡Gracias por jugar!");
        System.exit(0);
    }
    
    // Getters para la vista
    
    /**
     * @return La batalla actual o null si no hay batalla
     */
    public Batalla getBatallaActual() {
        return batallaActual;
    }
    
    /**
     * @return El modelo del juego
     */
    public ModeloJuego getModelo() {
        return modelo;
    }
    
    /**
     * @return El configurador de modos
     */
    public ConfiguradorModos getConfiguradorModos() {
        return configuradorModos;
    }
    
    /**
     * @return El generador de enemigos
     */
    public GeneradorEnemigos getGeneradorEnemigos() {
        return generadorEnemigos;
    }
    
    /**
     * @return El generador de ítems
     */
    public GeneradorItems getGeneradorItems() {
        return generadorItems;
    }
    
    /**
     * @return El cargador de CSV
     */
    public CargadorCSV getCargadorCSV() {
        return cargadorCSV;
    }
}