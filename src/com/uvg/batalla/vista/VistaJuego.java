package com.uvg.batalla.vista;

import com.uvg.batalla.controlador.ControladorJuego;
import com.uvg.batalla.modelo.batalla.Batalla;
import com.uvg.batalla.modelo.batalla.ConfiguracionBatalla;
import com.uvg.batalla.modelo.combatientes.ICombatiente;
import com.uvg.batalla.modelo.combatientes.jugadores.Jugador;
import com.uvg.batalla.modelo.combatientes.enemigos.Enemigo;
import com.uvg.batalla.modelo.combatientes.enemigos.EnemigoJefe;
import com.uvg.batalla.modelo.items.Item;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Clase Vista del patrón MVC - Interfaz gráfica completa con Swing.
 * Maneja toda la comunicación con el usuario a través de componentes gráficos.
 * IMPORTANTE: Esta es la ÚNICA clase (además de Main) que puede mostrar información al usuario.
 */
public class VistaJuego {
    private ControladorJuego controlador;
    
    // Componentes principales
    private JFrame ventanaPrincipal;
    private JPanel panelBatalla;
    private JPanel panelEstado;
    private JPanel panelAcciones;
    private JTextArea areaRegistro;
    private JTable tablaEstado;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollRegistro;
    
    // Estado actual
    private ICombatiente combatienteActivo;
    
    /**
     * Constructor que recibe la referencia al controlador
     * @param controlador El controlador del juego
     */
    public VistaJuego(ControladorJuego controlador) {
        this.controlador = controlador;
    }
    
    /**
     * Inicializa la interfaz gráfica principal
     */
    public void inicializarInterfaz() {
        ventanaPrincipal = new JFrame("Juego de Batalla por Turnos - UVG");
        ventanaPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventanaPrincipal.setSize(1200, 800);
        ventanaPrincipal.setLayout(new BorderLayout());
        ventanaPrincipal.setLocationRelativeTo(null); // Centrar en pantalla
        
        // Panel principal dividido
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        
        // Panel superior: Estado de batalla
        panelEstado = crearPanelEstado();
        splitPane.setTopComponent(panelEstado);
        
        // Panel inferior: dividido en registro y acciones
        JPanel panelInferior = new JPanel(new BorderLayout());
        
        areaRegistro = new JTextArea(6, 50);
        areaRegistro.setEditable(false);
        areaRegistro.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaRegistro.setBackground(new Color(245, 245, 245));
        scrollRegistro = new JScrollPane(areaRegistro);
        scrollRegistro.setBorder(BorderFactory.createTitledBorder("Registro de Acciones"));
        scrollRegistro.setPreferredSize(new Dimension(600, 150));
        panelInferior.add(scrollRegistro, BorderLayout.NORTH);
        
        panelAcciones = new JPanel();
        panelAcciones.setLayout(new FlowLayout());
        panelAcciones.setBorder(BorderFactory.createTitledBorder("Acciones"));
        panelAcciones.setPreferredSize(new Dimension(600, 120));
        panelInferior.add(panelAcciones, BorderLayout.CENTER);
        
        splitPane.setBottomComponent(panelInferior);
        splitPane.setDividerLocation(450);
        
        ventanaPrincipal.add(splitPane, BorderLayout.CENTER);
        
        // Agregar barra de menú
        crearBarraMenu();
        
        ventanaPrincipal.setVisible(true);
    }
    
    /**
     * Crea el panel de estado de batalla con tabla
     * @return El panel configurado
     */
    private JPanel crearPanelEstado() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columnas = {"Nombre", "Tipo", "HP", "Ataque", "Estado", "Inventario"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaEstado = new JTable(modeloTabla);
        tablaEstado.setFont(new Font("Arial", Font.PLAIN, 13));
        tablaEstado.setRowHeight(28);
        tablaEstado.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Configurar anchos de columnas
        tablaEstado.getColumnModel().getColumn(0).setPreferredWidth(120); // Nombre
        tablaEstado.getColumnModel().getColumn(1).setPreferredWidth(100); // Tipo
        tablaEstado.getColumnModel().getColumn(2).setPreferredWidth(80);  // HP
        tablaEstado.getColumnModel().getColumn(3).setPreferredWidth(70);  // Ataque
        tablaEstado.getColumnModel().getColumn(4).setPreferredWidth(80);  // Estado
        tablaEstado.getColumnModel().getColumn(5).setPreferredWidth(150); // Inventario
        
        JScrollPane scrollTabla = new JScrollPane(tablaEstado);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Estado del Campo de Batalla"));
        
        panel.add(scrollTabla, BorderLayout.CENTER);
        return panel;
    }
    
    /**
     * Crea la barra de menú de la aplicación
     */
    private void crearBarraMenu() {
        JMenuBar menuBar = new JMenuBar();
        
        // Menú Juego
        JMenu menuJuego = new JMenu("Juego");
        JMenuItem itemNuevaBatalla = new JMenuItem("Nueva Batalla");
        JMenuItem itemCargarCSV = new JMenuItem("Cargar CSV");
        JMenuItem itemResetear = new JMenuItem("Resetear Configuraciones");
        JMenuItem itemSalir = new JMenuItem("Salir");
        
        itemNuevaBatalla.addActionListener(e -> mostrarMenuModos());
        itemCargarCSV.addActionListener(e -> mostrarDialogoCargarCSV());
        itemResetear.addActionListener(e -> {
            if (confirmarAccion("¿Resetear todas las configuraciones a valores por defecto?")) {
                controlador.resetearConfiguraciones();
            }
        });
        itemSalir.addActionListener(e -> controlador.salirJuego());
        
        menuJuego.add(itemNuevaBatalla);
        menuJuego.addSeparator();
        menuJuego.add(itemCargarCSV);
        menuJuego.add(itemResetear);
        menuJuego.addSeparator();
        menuJuego.add(itemSalir);
        
        // Menú Estadísticas
        JMenu menuStats = new JMenu("Estadísticas");
        JMenuItem itemVerStats = new JMenuItem("Ver Estadísticas");
        JMenuItem itemHistorial = new JMenuItem("Historial de Batallas");
        JMenuItem itemLimpiarStats = new JMenuItem("Limpiar Estadísticas");
        
        itemVerStats.addActionListener(e -> mostrarEstadisticas());
        itemHistorial.addActionListener(e -> mostrarHistorialBatallas());
        itemLimpiarStats.addActionListener(e -> {
            if (confirmarAccion("¿Limpiar todas las estadísticas?")) {
                controlador.getModelo().reiniciarEstadisticas();
                mostrarMensaje("Estadísticas limpiadas");
            }
        });
        
        menuStats.add(itemVerStats);
        menuStats.add(itemHistorial);
        menuStats.addSeparator();
        menuStats.add(itemLimpiarStats);
        
        menuBar.add(menuJuego);
        menuBar.add(menuStats);
        
        ventanaPrincipal.setJMenuBar(menuBar);
    }
    
    /**
     * Muestra el menú principal con las opciones principales
     */
    public void mostrarMenuPrincipal() {
        panelAcciones.removeAll();
        panelAcciones.setLayout(new GridLayout(2, 3, 10, 10));
        
        JButton btnNuevaBatalla = new JButton("Nueva Batalla");
        JButton btnCargarCSV = new JButton("Cargar CSV");
        JButton btnEstadisticas = new JButton("Estadísticas");
        JButton btnHistorial = new JButton("Historial");
        JButton btnResetear = new JButton("Resetear");
        JButton btnSalir = new JButton("Salir");
        
        btnNuevaBatalla.addActionListener(e -> mostrarMenuModos());
        btnCargarCSV.addActionListener(e -> mostrarDialogoCargarCSV());
        btnEstadisticas.addActionListener(e -> mostrarEstadisticas());
        btnHistorial.addActionListener(e -> mostrarHistorialBatallas());
        btnResetear.addActionListener(e -> {
            if (confirmarAccion("¿Resetear configuraciones?")) {
                controlador.resetearConfiguraciones();
            }
        });
        btnSalir.addActionListener(e -> controlador.salirJuego());
        
        panelAcciones.add(btnNuevaBatalla);
        panelAcciones.add(btnCargarCSV);
        panelAcciones.add(btnEstadisticas);
        panelAcciones.add(btnHistorial);
        panelAcciones.add(btnResetear);
        panelAcciones.add(btnSalir);
        
        panelAcciones.revalidate();
        panelAcciones.repaint();
        
        // Limpiar tabla y registro
        modeloTabla.setRowCount(0);
        areaRegistro.setText("Bienvenido al Juego de Batalla por Turnos\nSelecciona una opción para comenzar.");
    }
    
    /**
     * Muestra el menú de selección de modos de batalla
     */
    public void mostrarMenuModos() {
        panelAcciones.removeAll();
        panelAcciones.setLayout(new GridLayout(3, 2, 10, 10));
        
        JButton btnClasico = new JButton("Modo Clásico");
        JButton btnBalanced = new JButton("Modo Balanced");
        JButton btnHard = new JButton("Modo Hard");
        JButton btnNightmare = new JButton("Modo Nightmare");
        JButton btnCustom = new JButton("Modo Custom");
        JButton btnVolver = new JButton("Volver");
        
        btnClasico.setToolTipText("1G + 1E vs 1-3 enemigos aleatorios");
        btnBalanced.setToolTipText("1G + 1E vs 2 enemigos fijos");
        btnHard.setToolTipText("1G + 1E vs 3-4 enemigos aleatorios");
        btnNightmare.setToolTipText("1G + 1E vs 4-5 enemigos aleatorios");
        btnCustom.setToolTipText("Configuración personalizada");
        
        btnClasico.addActionListener(e -> {
            ConfiguracionBatalla config = controlador.getConfiguradorModos().configurarModoClasico();
            controlador.crearNuevaBatalla(config);
        });
        
        btnBalanced.addActionListener(e -> {
            ConfiguracionBatalla config = controlador.getConfiguradorModos().configurarModoBalanced();
            controlador.crearNuevaBatalla(config);
        });
        
        btnHard.addActionListener(e -> {
            ConfiguracionBatalla config = controlador.getConfiguradorModos().configurarModoHard();
            controlador.crearNuevaBatalla(config);
        });
        
        btnNightmare.addActionListener(e -> {
            ConfiguracionBatalla config = controlador.getConfiguradorModos().configurarModoNightmare();
            controlador.crearNuevaBatalla(config);
        });
        
        btnCustom.addActionListener(e -> {
            ConfiguracionBatalla config = controlador.getConfiguradorModos().configurarModoCustom();
            controlador.crearNuevaBatalla(config);
        });
        
        btnVolver.addActionListener(e -> mostrarMenuPrincipal());
        
        panelAcciones.add(btnClasico);
        panelAcciones.add(btnBalanced);
        panelAcciones.add(btnHard);
        panelAcciones.add(btnNightmare);
        panelAcciones.add(btnCustom);
        panelAcciones.add(btnVolver);
        
        panelAcciones.revalidate();
        panelAcciones.repaint();
        
        areaRegistro.setText("Selecciona un modo de batalla:\n\n" +
                           "• Clásico: Equilibrado para principiantes\n" +
                           "• Balanced: Batalla equilibrada\n" +
                           "• Hard: Mayor desafío\n" +
                           "• Nightmare: Extremadamente difícil\n" +
                           "• Custom: Configura tu propia batalla");
    }
    
    /**
     * Actualiza la tabla con el estado actual de la batalla
     * @param batalla La batalla actual
     */
    public void mostrarEstadoBatalla(Batalla batalla) {
        // Limpiar tabla
        modeloTabla.setRowCount(0);
        
        // Agregar equipo bueno
        for (Jugador jugador : batalla.getEquipoBueno()) {
            String tipo = jugador instanceof com.uvg.batalla.modelo.combatientes.jugadores.Guerrero ? 
                         "Guerrero" : "Explorador";
            String estado = jugador.isAlive() ? 
                           (batalla.combatienteYaActuo(jugador) ? "Actuó" : "Pendiente") : 
                           "Muerto";
            
            String inventario = "";
            if (jugador.hasItems()) {
                inventario = jugador.getInventario().size() + " ítems";
            } else {
                inventario = "Sin ítems";
            }
            
            // Colorear fila según estado
            modeloTabla.addRow(new Object[]{
                jugador.getName(),
                tipo,
                jugador.getHealth() + "/" + jugador.getMaxHealth(),
                jugador.getAttackPower(),
                estado,
                inventario
            });
        }
        
        // Separador visual
        modeloTabla.addRow(new Object[]{"--- ENEMIGOS ---", "---", "---", "---", "---", "---"});
        
        // Agregar enemigos
        for (Enemigo enemigo : batalla.getEquipoMalo()) {
            String tipo = enemigo.getTipoEnemigo();
            String estado = enemigo.isAlive() ? 
                           (batalla.combatienteYaActuo(enemigo) ? "Actuó" : "Pendiente") : 
                           "Muerto";
            
            String habilidades = "";
            if (enemigo instanceof EnemigoJefe) {
                EnemigoJefe jefe = (EnemigoJefe) enemigo;
                habilidades = "Habilidad: " + jefe.getHabilidadJefe();
            } else {
                habilidades = "Habilidad especial";
            }
            
            modeloTabla.addRow(new Object[]{
                enemigo.getName(),
                tipo,
                enemigo.getHealth() + "/" + enemigo.getMaxHealth(),
                enemigo.getAttackPower(),
                estado,
                habilidades
            });
        }
        
        // Información de la batalla
        int[] stats = batalla.getEstadisticasBatalla();
        areaRegistro.append("\n--- ESTADO BATALLA ---\n");
        areaRegistro.append("Ronda: " + batalla.getRondaActual() + "\n");
        areaRegistro.append("Turno: " + batalla.getTurnoActual() + "\n");
        areaRegistro.append("Aliados vivos: " + stats[0] + " | Enemigos vivos: " + stats[1] + "\n");
    }
    
    /**
     * Muestra las acciones disponibles para un personaje
     * @param combatiente El combatiente que debe actuar
     */
    public void mostrarAccionesPersonaje(ICombatiente combatiente) {
        this.combatienteActivo = combatiente;
        panelAcciones.removeAll();
        panelAcciones.setLayout(new GridLayout(3, 2, 10, 10));
        
        JLabel lblTurno = new JLabel("Turno de: " + combatiente.getName(), SwingConstants.CENTER);
        lblTurno.setFont(new Font("Arial", Font.BOLD, 16));
        lblTurno.setOpaque(true);
        lblTurno.setBackground(combatiente instanceof Jugador ? Color.LIGHT_GRAY : Color.PINK);
        panelAcciones.add(lblTurno);
        
        JButton btnAtacar = new JButton("Atacar");
        JButton btnPasar = new JButton("Pasar Turno");
        
        // Botones específicos según tipo
        if (combatiente instanceof Jugador) {
            Jugador jugador = (Jugador) combatiente;
            
            JButton btnUsarItem = new JButton("Usar Ítem");
            JButton btnInventario = new JButton("Ver Inventario");
            JButton btnHuir = new JButton("Huir");
            
            btnAtacar.addActionListener(e -> accionAtacarJugador());
            
            if (jugador.hasItems()) {
                btnUsarItem.addActionListener(e -> accionUsarItem(jugador));
                panelAcciones.add(btnUsarItem);
            } else {
                JLabel lblSinItems = new JLabel("Sin ítems", SwingConstants.CENTER);
                panelAcciones.add(lblSinItems);
            }
            
            btnInventario.addActionListener(e -> mostrarInventario(jugador));
            btnHuir.addActionListener(e -> {
                if (confirmarAccion("¿Seguro que quieres huir de la batalla?")) {
                    controlador.procesarAccionJugador("HUIR", combatiente, new Object[]{});
                }
            });
            
            panelAcciones.add(btnAtacar);
            panelAcciones.add(btnInventario);
            panelAcciones.add(btnPasar);
            panelAcciones.add(btnHuir);
            
        } else if (combatiente instanceof Enemigo) {
            Enemigo enemigo = (Enemigo) combatiente;
            
            JButton btnHabilidad = new JButton("Habilidad Especial");
            btnHabilidad.setEnabled(enemigo.habilidadDisponible());
            if (!enemigo.habilidadDisponible()) {
                btnHabilidad.setText("Habilidad (CD: " + enemigo.getCooldownHabilidad() + ")");
            }
            
            btnAtacar.addActionListener(e -> accionAtacarEnemigo());
            btnHabilidad.addActionListener(e -> accionHabilidadEspecial(enemigo));
            
            panelAcciones.add(btnAtacar);
            panelAcciones.add(btnHabilidad);
            
            if (combatiente instanceof EnemigoJefe) {
                JButton btnHabilidadJefe = new JButton("Habilidad de Jefe");
                EnemigoJefe jefe = (EnemigoJefe) combatiente;
                btnHabilidadJefe.setEnabled(jefe.habilidadJefeDisponible());
                if (!jefe.habilidadJefeDisponible()) {
                    btnHabilidadJefe.setText("Jefe (CD: " + jefe.getCooldownHabilidadJefe() + ")");
                }
                btnHabilidadJefe.addActionListener(e -> accionHabilidadJefe(jefe));
                panelAcciones.add(btnHabilidadJefe);
            } else {
                panelAcciones.add(new JLabel("")); // Espacio vacío
            }
            
            panelAcciones.add(btnPasar);
            panelAcciones.add(new JLabel("")); // Espacio vacío
        }
        
        btnPasar.addActionListener(e -> {
            if (combatiente instanceof Jugador) {
                controlador.procesarAccionJugador("PASAR", combatiente, new Object[]{});
            } else {
                controlador.procesarAccionEnemigo("PASAR", combatiente, new Object[]{});
            }
        });
        
        panelAcciones.revalidate();
        panelAcciones.repaint();
    }
    
    /**
     * Acción de ataque para jugadores
     */
    private void accionAtacarJugador() {
        Batalla batalla = controlador.getBatallaActual();
        List<Enemigo> enemigosVivos = batalla.getEquipoMaloVivo();
        
        ICombatiente objetivo = solicitarSeleccionObjetivo(new ArrayList<>(enemigosVivos));
        
        if (objetivo != null) {
            controlador.procesarAccionJugador("ATACAR", combatienteActivo, new Object[]{objetivo});
        }
    }
    
    /**
     * Acción de ataque para enemigos
     */
    private void accionAtacarEnemigo() {
        Batalla batalla = controlador.getBatallaActual();
        List<Jugador> jugadoresVivos = batalla.getEquipoBuenoVivo();
        
        ICombatiente objetivo = solicitarSeleccionObjetivo(new ArrayList<>(jugadoresVivos));
        
        if (objetivo != null) {
            controlador.procesarAccionEnemigo("ATACAR", combatienteActivo, new Object[]{objetivo});
        }
    }
    
    /**
     * Acción de usar ítem para jugadores
     * @param jugador El jugador que usa el ítem
     */
    private void accionUsarItem(Jugador jugador) {
        List<Item> inventario = jugador.getInventario();
        
        if (inventario.isEmpty()) {
            mostrarMensaje("No tienes ítems disponibles!");
            return;
        }
        
        Item itemSeleccionado = solicitarSeleccionItem(inventario);
        
        if (itemSeleccionado == null) {
            return; // Usuario canceló
        }
        
        // Determinar objetivos según el ítem
        Batalla batalla = controlador.getBatallaActual();
        List<ICombatiente> objetivos = new ArrayList<>();
        
        String nombreItem = itemSeleccionado.getName();
        
        if (nombreItem.contains("Bomba")) {
            // Bomba afecta a todos los aliados
            objetivos.addAll(batalla.getEquipoBuenoVivo());
        } else {
            // Poción afecta a un solo objetivo
            ICombatiente objetivo = solicitarSeleccionObjetivo(new ArrayList<>(batalla.getEquipoBuenoVivo()));
            if (objetivo != null) {
                objetivos.add(objetivo);
            } else {
                return; // Usuario canceló
            }
        }
        
        int indexItem = inventario.indexOf(itemSeleccionado);
        controlador.procesarAccionJugador("USAR_ITEM", combatienteActivo, 
                                         new Object[]{indexItem, objetivos});
    }
    
    /**
     * Acción de habilidad especial para enemigos
     * @param enemigo El enemigo que usa la habilidad
     */
    private void accionHabilidadEspecial(Enemigo enemigo) {
        if (!enemigo.habilidadDisponible()) {
            mostrarMensaje("Habilidad especial en cooldown!");
            return;
        }
        
        Batalla batalla = controlador.getBatallaActual();
        List<Jugador> jugadoresVivos = batalla.getEquipoBuenoVivo();
        
        ICombatiente objetivo = solicitarSeleccionObjetivo(new ArrayList<>(jugadoresVivos));
        
        if (objetivo != null) {
            controlador.procesarAccionEnemigo("HABILIDAD_ESPECIAL", combatienteActivo, 
                                             new Object[]{objetivo});
        }
    }
    
    /**
     * Acción de habilidad de jefe para enemigos jefe
     * @param jefe El jefe que usa la habilidad
     */
    private void accionHabilidadJefe(EnemigoJefe jefe) {
        if (!jefe.habilidadJefeDisponible()) {
            mostrarMensaje("Habilidad de jefe en cooldown!");
            return;
        }
        
        Batalla batalla = controlador.getBatallaActual();
        List<ICombatiente> targets = new ArrayList<>();
        
        if (jefe instanceof com.uvg.batalla.modelo.combatientes.enemigos.OrcoJefe) {
            // Rugido de Guerra afecta a todos los enemigos aliados
            targets.addAll(batalla.getEquipoMaloVivo());
        } else if (jefe instanceof com.uvg.batalla.modelo.combatientes.enemigos.EsqueletoJefe) {
            // Maldición afecta a un jugador
            List<Jugador> jugadoresVivos = batalla.getEquipoBuenoVivo();
            ICombatiente objetivo = solicitarSeleccionObjetivo(new ArrayList<>(jugadoresVivos));
            if (objetivo != null) {
                targets.add(objetivo);
            }
        }
        
        if (!targets.isEmpty()) {
            controlador.procesarAccionEnemigo("HABILIDAD_JEFE", combatienteActivo, 
                                             new Object[]{targets});
        }
    }
    
    /**
     * Solicita al usuario que seleccione un objetivo de una lista
     * @param combatientes Lista de combatientes disponibles
     * @return El combatiente seleccionado o null si se canceló
     */
    public ICombatiente solicitarSeleccionObjetivo(List<ICombatiente> combatientes) {
        if (combatientes.isEmpty()) {
            mostrarMensaje("No hay objetivos disponibles!");
            return null;
        }
        
        String[] opciones = new String[combatientes.size()];
        for (int i = 0; i < combatientes.size(); i++) {
            ICombatiente c = combatientes.get(i);
            opciones[i] = String.format("%s (%d/%d HP)", 
                                       c.getName(), c.getHealth(), c.getMaxHealth());
        }
        
        String seleccion = (String) JOptionPane.showInputDialog(
            ventanaPrincipal,
            "Selecciona un objetivo:",
            "Selección de Objetivo",
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
        
        if (seleccion == null) {
            return null; // Usuario canceló
        }
        
        // Encontrar el índice seleccionado
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(seleccion)) {
                return combatientes.get(i);
            }
        }
        
        return null;
    }
    
    /**
     * Solicita al usuario que seleccione un ítem de una lista
     * @param items Lista de ítems disponibles
     * @return El ítem seleccionado o null si se canceló
     */
    public Item solicitarSeleccionItem(List<Item> items) {
        if (items.isEmpty()) {
            mostrarMensaje("No hay ítems disponibles!");
            return null;
        }
        
        String[] opciones = new String[items.size()];
        for (int i = 0; i < items.size(); i++) {
            opciones[i] = items.get(i).toString();
        }
        
        String seleccion = (String) JOptionPane.showInputDialog(
            ventanaPrincipal,
            "Selecciona un ítem:",
            "Inventario",
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
        
        if (seleccion == null) {
            return null; // Usuario canceló
        }
        
        // Encontrar el índice seleccionado
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(seleccion)) {
                return items.get(i);
            }
        }
        
        return null;
    }
    
    /**
     * Solicita al usuario una cantidad dentro de un rango
     * @param mensaje Mensaje a mostrar
     * @param min Valor mínimo
     * @param max Valor máximo
     * @return La cantidad seleccionada
     */
    public int solicitarCantidad(String mensaje, int min, int max) {
        String input = JOptionPane.showInputDialog(
            ventanaPrincipal,
            mensaje + " (Min: " + min + ", Max: " + max + ")",
            "Configuración",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input == null) {
            return min; // Usuario canceló, retornar mínimo
        }
        
        try {
            int valor = Integer.parseInt(input);
            if (valor < min) return min;
            if (valor > max) return max;
            return valor;
        } catch (NumberFormatException e) {
            mostrarMensaje("Valor inválido, usando " + min);
            return min;
        }
    }
    
    /**
     * Muestra un mensaje en el área de registro
     * @param mensaje El mensaje a mostrar
     */
    public void mostrarMensaje(String mensaje) {
        if (areaRegistro != null) {
            areaRegistro.append(mensaje + "\n");
            areaRegistro.setCaretPosition(areaRegistro.getDocument().getLength());
        }
    }
    
    /**
     * Actualiza el registro de acciones con una lista nueva
     * @param acciones Lista de acciones a mostrar
     */
    public void actualizarRegistroAcciones(List<String> acciones) {
        if (areaRegistro != null) {
            StringBuilder sb = new StringBuilder();
            for (String accion : acciones) {
                sb.append(accion).append("\n");
            }
            areaRegistro.setText(sb.toString());
            areaRegistro.setCaretPosition(areaRegistro.getDocument().getLength());
        }
    }
    
    /**
     * Muestra el resultado final de una batalla
     * @param resultado Mensaje del resultado
     */
    public void mostrarResultadoBatalla(String resultado) {
        JOptionPane.showMessageDialog(
            ventanaPrincipal,
            resultado,
            "Fin de Batalla",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Solicita confirmación al usuario
     * @param mensaje Mensaje de confirmación
     * @return true si el usuario confirmó
     */
    public boolean confirmarAccion(String mensaje) {
        int respuesta = JOptionPane.showConfirmDialog(
            ventanaPrincipal,
            mensaje,
            "Confirmación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        return respuesta == JOptionPane.YES_OPTION;
    }
    
    /**
     * Muestra las estadísticas del juego
     */
    private void mostrarEstadisticas() {
        Map<String, Integer> stats = controlador.getModelo().getEstadisticas();
        String resumen = controlador.getModelo().getResumenEstadisticas();
        
        JTextArea textArea = new JTextArea(15, 40);
        textArea.setText(resumen);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        JOptionPane.showMessageDialog(
            ventanaPrincipal,
            scrollPane,
            "Estadísticas del Juego",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Muestra el historial de batallas
     */
    private void mostrarHistorialBatallas() {
        List<String> historial = controlador.getModelo().getHistorialBatallas();
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== HISTORIAL DE BATALLAS ===\n\n");
        
        if (historial.isEmpty()) {
            sb.append("No hay batallas registradas aún.");
        } else {
            for (int i = 0; i < historial.size(); i++) {
                sb.append((i + 1)).append(". ").append(historial.get(i)).append("\n");
            }
        }
        
        JTextArea textArea = new JTextArea(12, 40);
        textArea.setText(sb.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        JOptionPane.showMessageDialog(
            ventanaPrincipal,
            scrollPane,
            "Historial de Batallas",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Muestra el inventario de un jugador
     * @param jugador El jugador cuyo inventario mostrar
     */
    public void mostrarInventario(Jugador jugador) {
        List<Item> inventario = jugador.getInventario();
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== INVENTARIO DE ").append(jugador.getName()).append(" ===\n\n");
        sb.append("Capacidad: ").append(inventario.size()).append("/").append(jugador.getMaxItems()).append("\n\n");
        
        if (inventario.isEmpty()) {
            sb.append("(Inventario vacío)");
        } else {
            for (int i = 0; i < inventario.size(); i++) {
                sb.append((i + 1)).append(". ").append(inventario.get(i)).append("\n");
            }
        }
        
        JTextArea textArea = new JTextArea(10, 35);
        textArea.setText(sb.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        JOptionPane.showMessageDialog(
            ventanaPrincipal,
            scrollPane,
            "Inventario",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    /**
     * Muestra diálogo para cargar archivos CSV
     */
    private void mostrarDialogoCargarCSV() {
        String[] opciones = {"Cargar Jugadores", "Cargar Enemigos", "Cargar Ambos", "Cancelar"};
        
        int seleccion = JOptionPane.showOptionDialog(
            ventanaPrincipal,
            "¿Qué configuración deseas cargar?",
            "Cargar Configuración CSV",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV", "csv"));
        
        switch (seleccion) {
            case 0: // Cargar Jugadores
                fileChooser.setDialogTitle("Seleccionar archivo CSV de jugadores");
                if (fileChooser.showOpenDialog(ventanaPrincipal) == JFileChooser.APPROVE_OPTION) {
                    String archivo = fileChooser.getSelectedFile().getAbsolutePath();
                    controlador.cargarConfiguracionJugadores(archivo);
                }
                break;
                
            case 1: // Cargar Enemigos
                fileChooser.setDialogTitle("Seleccionar archivo CSV de enemigos");
                if (fileChooser.showOpenDialog(ventanaPrincipal) == JFileChooser.APPROVE_OPTION) {
                    String archivo = fileChooser.getSelectedFile().getAbsolutePath();
                    controlador.cargarConfiguracionEnemigos(archivo);
                }
                break;
                
            case 2: // Cargar Ambos
                fileChooser.setDialogTitle("Seleccionar archivo CSV de jugadores");
                if (fileChooser.showOpenDialog(ventanaPrincipal) == JFileChooser.APPROVE_OPTION) {
                    String archivoJugadores = fileChooser.getSelectedFile().getAbsolutePath();
                    
                    fileChooser.setDialogTitle("Seleccionar archivo CSV de enemigos");
                    if (fileChooser.showOpenDialog(ventanaPrincipal) == JFileChooser.APPROVE_OPTION) {
                        String archivoEnemigos = fileChooser.getSelectedFile().getAbsolutePath();
                        controlador.cargarConfiguracion(archivoJugadores, archivoEnemigos);
                    }
                }
                break;
                
            default:
                // Cancelar - no hacer nada
                break;
        }
    }
}