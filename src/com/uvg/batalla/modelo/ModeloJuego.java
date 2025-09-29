package com.uvg.batalla.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase del Modelo en el patrón MVC.
 * Almacena datos del juego, configuraciones y estadísticas de la sesión.
 */
public class ModeloJuego {
    private Map<String, Object> configuraciones;
    private Map<String, Integer> estadisticasPartida;
    private List<String> historialBatallas;
    private Map<String, String> configuracionesCSV;
    
    /**
     * Constructor que inicializa el modelo con valores por defecto
     */
    public ModeloJuego() {
        this.configuraciones = new HashMap<>();
        this.estadisticasPartida = new HashMap<>();
        this.historialBatallas = new ArrayList<>();
        this.configuracionesCSV = new HashMap<>();
        inicializarEstadisticas();
        inicializarConfiguraciones();
    }
    
    /**
     * Inicializa las estadísticas del juego con valores en cero
     */
    private void inicializarEstadisticas() {
        estadisticasPartida.put("batallasGanadas", 0);
        estadisticasPartida.put("batallasPerdidas", 0);
        estadisticasPartida.put("enemigosderrotados", 0);
        estadisticasPartida.put("danioTotalCausado", 0);
        estadisticasPartida.put("danioTotalRecibido", 0);
        estadisticasPartida.put("itemsUsados", 0);
        estadisticasPartida.put("habilidadesEspecialesUsadas", 0);
    }
    
    /**
     * Inicializa configuraciones por defecto del juego
     */
    private void inicializarConfiguraciones() {
        configuraciones.put("modoActual", "Clásico");
        configuraciones.put("dificultad", "Normal");
        configuraciones.put("sonidoActivado", true);
        configuraciones.put("animacionesActivadas", true);
        configuraciones.put("modoDebug", false);
    }
    
    /**
     * Establece una configuración específica
     * @param clave La clave de configuración
     * @param valor El valor a establecer
     */
    public void setConfiguracion(String clave, Object valor) {
        if (clave != null && valor != null) {
            configuraciones.put(clave, valor);
        }
    }
    
    /**
     * Obtiene una configuración específica
     * @param clave La clave de configuración
     * @return El valor de la configuración o null si no existe
     */
    public Object getConfiguracion(String clave) {
        return configuraciones.get(clave);
    }
    
    /**
     * Obtiene una configuración como String con valor por defecto
     * @param clave La clave de configuración
     * @param valorPorDefecto Valor a retornar si no existe la clave
     * @return El valor de la configuración como String
     */
    public String getConfiguracionString(String clave, String valorPorDefecto) {
        Object valor = configuraciones.get(clave);
        return valor != null ? valor.toString() : valorPorDefecto;
    }
    
    /**
     * Obtiene una configuración como boolean con valor por defecto
     * @param clave La clave de configuración
     * @param valorPorDefecto Valor a retornar si no existe la clave
     * @return El valor de la configuración como boolean
     */
    public boolean getConfiguracionBoolean(String clave, boolean valorPorDefecto) {
        Object valor = configuraciones.get(clave);
        if (valor instanceof Boolean) {
            return (Boolean) valor;
        }
        return valorPorDefecto;
    }
    
    /**
     * Actualiza una estadística sumando el valor especificado
     * @param estadistica La estadística a actualizar
     * @param valor El valor a sumar
     */
    public void actualizarEstadisticas(String estadistica, int valor) {
        if (estadisticasPartida.containsKey(estadistica)) {
            int valorActual = estadisticasPartida.get(estadistica);
            estadisticasPartida.put(estadistica, valorActual + valor);
        }
    }
    
    /**
     * Establece directamente el valor de una estadística
     * @param estadistica La estadística a establecer
     * @param valor El nuevo valor
     */
    public void setEstadistica(String estadistica, int valor) {
        estadisticasPartida.put(estadistica, Math.max(0, valor));
    }
    
    /**
     * Obtiene el valor de una estadística específica
     * @param estadistica La estadística a consultar
     * @return El valor de la estadística o 0 si no existe
     */
    public int getEstadistica(String estadistica) {
        return estadisticasPartida.getOrDefault(estadistica, 0);
    }
    
    /**
     * @return Una copia del mapa de estadísticas
     */
    public Map<String, Integer> getEstadisticas() {
        return new HashMap<>(estadisticasPartida);
    }
    
    /**
     * Agrega un resultado de batalla al historial
     * @param resultado Descripción del resultado de la batalla
     */
    public void agregarResultadoBatalla(String resultado) {
        if (resultado != null && !resultado.trim().isEmpty()) {
            historialBatallas.add(resultado);
            
            // Mantener solo los últimos 10 resultados
            if (historialBatallas.size() > 10) {
                historialBatallas.remove(0);
            }
        }
    }
    
    /**
     * @return Una copia de la lista del historial de batallas
     */
    public List<String> getHistorialBatallas() {
        return new ArrayList<>(historialBatallas);
    }
    
    /**
     * Limpia el historial de batallas
     */
    public void limpiarHistorial() {
        historialBatallas.clear();
    }
    
    /**
     * Reinicia todas las estadísticas a cero
     */
    public void reiniciarEstadisticas() {
        estadisticasPartida.clear();
        historialBatallas.clear();
        inicializarEstadisticas();
    }
    
    /**
     * Establece la ruta de un archivo de configuración CSV
     * @param tipo El tipo de configuración ("jugadores", "enemigos", "items", "modos")
     * @param ruta La ruta del archivo
     */
    public void setRutaConfiguracionCSV(String tipo, String ruta) {
        if (tipo != null && ruta != null) {
            configuracionesCSV.put(tipo, ruta);
        }
    }
    
    /**
     * Obtiene la ruta de un archivo de configuración CSV
     * @param tipo El tipo de configuración
     * @return La ruta del archivo o null si no está configurada
     */
    public String getRutaConfiguracionCSV(String tipo) {
        return configuracionesCSV.get(tipo);
    }
    
    /**
     * Verifica si hay configuraciones CSV cargadas
     * @return true si al menos una configuración CSV está definida
     */
    public boolean tieneConfiguracionesCSV() {
        return !configuracionesCSV.isEmpty();
    }
    
    /**
     * Calcula el porcentaje de victorias
     * @return Porcentaje de victorias (0-100)
     */
    public double calcularPorcentajeVictorias() {
        int ganadas = getEstadistica("batallasGanadas");
        int perdidas = getEstadistica("batallasPerdidas");
        int total = ganadas + perdidas;
        
        if (total == 0) {
            return 0.0;
        }
        
        return (double) ganadas / total * 100.0;
    }
    
    /**
     * Calcula el ratio de daño (causado vs recibido)
     * @return Ratio de daño como double
     */
    public double calcularRatioDanio() {
        int causado = getEstadistica("danioTotalCausado");
        int recibido = getEstadistica("danioTotalRecibido");
        
        if (recibido == 0) {
            return causado > 0 ? Double.MAX_VALUE : 0.0;
        }
        
        return (double) causado / recibido;
    }
    
    /**
     * Obtiene estadísticas resumidas como texto
     * @return String con resumen de estadísticas
     */
    public String getResumenEstadisticas() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ESTADÍSTICAS DEL JUEGO ===\n");
        sb.append("Batallas Ganadas: ").append(getEstadistica("batallasGanadas")).append("\n");
        sb.append("Batallas Perdidas: ").append(getEstadistica("batallasPerdidas")).append("\n");
        sb.append("Porcentaje de Victorias: ").append(String.format("%.1f%%", calcularPorcentajeVictorias())).append("\n");
        sb.append("Enemigos Derrotados: ").append(getEstadistica("enemigosderrotados")).append("\n");
        sb.append("Daño Total Causado: ").append(getEstadistica("danioTotalCausado")).append("\n");
        sb.append("Daño Total Recibido: ").append(getEstadistica("danioTotalRecibido")).append("\n");
        sb.append("Ítems Usados: ").append(getEstadistica("itemsUsados")).append("\n");
        sb.append("Habilidades Especiales: ").append(getEstadistica("habilidadesEspecialesUsadas")).append("\n");
        
        return sb.toString();
    }
    
    /**
     * Exporta todas las configuraciones como un mapa
     * @return Mapa con todas las configuraciones actuales
     */
    public Map<String, Object> exportarConfiguraciones() {
        Map<String, Object> export = new HashMap<>();
        export.putAll(configuraciones);
        export.put("estadisticas", new HashMap<>(estadisticasPartida));
        export.put("historial", new ArrayList<>(historialBatallas));
        export.put("configuracionesCSV", new HashMap<>(configuracionesCSV));
        
        return export;
    }
    
    /**
     * Importa configuraciones desde un mapa
     * @param configuracionesImportadas El mapa de configuraciones a importar
     */
    @SuppressWarnings("unchecked")
    public void importarConfiguraciones(Map<String, Object> configuracionesImportadas) {
        if (configuracionesImportadas == null) return;
        
        // Importar configuraciones generales
        for (Map.Entry<String, Object> entry : configuracionesImportadas.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            
            if ("estadisticas".equals(key) && value instanceof Map) {
                Map<String, Integer> stats = (Map<String, Integer>) value;
                estadisticasPartida.putAll(stats);
            } else if ("historial".equals(key) && value instanceof List) {
                List<String> hist = (List<String>) value;
                historialBatallas.clear();
                historialBatallas.addAll(hist);
            } else if ("configuracionesCSV".equals(key) && value instanceof Map) {
                Map<String, String> csvConfigs = (Map<String, String>) value;
                configuracionesCSV.putAll(csvConfigs);
            } else if (!"estadisticas".equals(key) && !"historial".equals(key) && !"configuracionesCSV".equals(key)) {
                configuraciones.put(key, value);
            }
        }
    }
}