package com.uvg.batalla.utilidades;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Clase utilitaria que carga configuraciones desde archivos CSV.
 */
public class CargadorCSV {
    
    /**
     * Carga configuración de jugadores desde un archivo CSV
     * Formato esperado: Tipo,Health,Attack,MaxItems
     * @param archivo Ruta del archivo CSV
     * @return Mapa con configuraciones por tipo de jugador
     */
    public Map<String, Map<String, Object>> cargarConfiguracionJugadores(String archivo) {
        Map<String, Map<String, Object>> configuraciones = new HashMap<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            
            // Saltar encabezado
            linea = br.readLine();
            
            while ((linea = br.readLine()) != null) {
                String[] datos = procesarLineaCSV(linea);
                
                if (datos.length >= 4) {
                    String tipo = datos[0].trim(); // "Guerrero" o "Explorador"
                    int health = convertirAEntero(datos[1]);
                    int attack = convertirAEntero(datos[2]);
                    int maxItems = convertirAEntero(datos[3]);
                    
                    Map<String, Object> stats = new HashMap<>();
                    stats.put("health", health);
                    stats.put("attack", attack);
                    stats.put("maxItems", maxItems);
                    
                    configuraciones.put(tipo, stats);
                }
            }
        } catch (IOException e) {
            // Retornar configuraciones vacías si falla la carga
            return new HashMap<>();
        }
        
        return configuraciones;
    }
    
    /**
     * Carga configuración de enemigos desde un archivo CSV
     * Formato esperado: Tipo,Health,Attack
     * @param archivo Ruta del archivo CSV
     * @return Mapa con configuraciones por tipo de enemigo
     */
    public Map<String, Map<String, Object>> cargarConfiguracionEnemigos(String archivo) {
        Map<String, Map<String, Object>> configuraciones = new HashMap<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            
            // Saltar encabezado
            linea = br.readLine();
            
            while ((linea = br.readLine()) != null) {
                String[] datos = procesarLineaCSV(linea);
                
                if (datos.length >= 3) {
                    String tipo = datos[0].trim(); // "Orco", "Esqueleto", "OrcoJefe", etc.
                    int health = convertirAEntero(datos[1]);
                    int attack = convertirAEntero(datos[2]);
                    
                    Map<String, Object> stats = new HashMap<>();
                    stats.put("health", health);
                    stats.put("attack", attack);
                    
                    configuraciones.put(tipo, stats);
                }
            }
        } catch (IOException e) {
            return new HashMap<>();
        }
        
        return configuraciones;
    }
    
    /**
     * Carga configuración de ítems desde un archivo CSV
     * Formato esperado: Nombre,Cantidad,Efecto
     * @param archivo Ruta del archivo CSV
     * @return Mapa con configuraciones por tipo de ítem
     */
    public Map<String, Map<String, Object>> cargarConfiguracionItems(String archivo) {
        Map<String, Map<String, Object>> configuraciones = new HashMap<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            
            // Saltar encabezado
            linea = br.readLine();
            
            while ((linea = br.readLine()) != null) {
                String[] datos = procesarLineaCSV(linea);
                
                if (datos.length >= 3) {
                    String nombre = datos[0].trim(); // "PocionVida", "PocionAtaque", etc.
                    int cantidad = convertirAEntero(datos[1]);
                    int efecto = convertirAEntero(datos[2]);
                    
                    Map<String, Object> config = new HashMap<>();
                    config.put("cantidad", cantidad);
                    config.put("efecto", efecto);
                    
                    configuraciones.put(nombre, config);
                }
            }
        } catch (IOException e) {
            return new HashMap<>();
        }
        
        return configuraciones;
    }
    
    /**
     * Carga configuración de modos de batalla desde un archivo CSV
     * Formato esperado: Modo,Guerreros,Exploradores,Enemigos
     * @param archivo Ruta del archivo CSV
     * @return Mapa con configuraciones por modo
     */
    public Map<String, Map<String, Object>> cargarConfiguracionModos(String archivo) {
        Map<String, Map<String, Object>> configuraciones = new HashMap<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            
            // Saltar encabezado
            linea = br.readLine();
            
            while ((linea = br.readLine()) != null) {
                String[] datos = procesarLineaCSV(linea);
                
                if (datos.length >= 4) {
                    String modo = datos[0].trim(); // "Clasico", "Balanced", etc.
                    int guerreros = convertirAEntero(datos[1]);
                    int exploradores = convertirAEntero(datos[2]);
                    int enemigos = convertirAEntero(datos[3]);
                    
                    Map<String, Object> config = new HashMap<>();
                    config.put("guerreros", guerreros);
                    config.put("exploradores", exploradores);
                    config.put("enemigos", enemigos);
                    
                    configuraciones.put(modo, config);
                }
            }
        } catch (IOException e) {
            return new HashMap<>();
        }
        
        return configuraciones;
    }
    
    /**
     * Procesa una línea CSV considerando posibles comas en campos entrecomillados
     * @param linea La línea a procesar
     * @return Array de campos separados
     */
    private String[] procesarLineaCSV(String linea) {
        if (linea == null || linea.trim().isEmpty()) {
            return new String[0];
        }
        
        // Procesamiento simple de CSV - dividir por comas
        // Para una implementación más robusta, se manejarían campos entrecomillados
        String[] campos = linea.split(",");
        
        // Limpiar espacios en blanco de cada campo
        for (int i = 0; i < campos.length; i++) {
            campos[i] = campos[i].trim();
            // Remover comillas si las hay
            if (campos[i].startsWith("\"") && campos[i].endsWith("\"") && campos[i].length() > 1) {
                campos[i] = campos[i].substring(1, campos[i].length() - 1);
            }
        }
        
        return campos;
    }
    
    /**
     * Convierte una cadena a entero con manejo de errores
     * @param valor La cadena a convertir
     * @return El valor entero, o 0 si hay error
     */
    private int convertirAEntero(String valor) {
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    /**
     * Convierte una cadena a double con manejo de errores
     * @param valor La cadena a convertir
     * @return El valor double, o 0.0 si hay error
     */
    private double convertirADouble(String valor) {
        try {
            return Double.parseDouble(valor.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    /**
     * Valida que un archivo existe y es accesible
     * @param archivo Ruta del archivo
     * @return true si el archivo es válido
     */
    public boolean validarArchivo(String archivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    
    /**
     * Cuenta el número de líneas de datos en un archivo CSV (excluyendo encabezado)
     * @param archivo Ruta del archivo
     * @return Número de líneas de datos, o -1 si hay error
     */
    public int contarLineasDatos(String archivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            int contador = 0;
            String linea;
            
            // Saltar encabezado
            br.readLine();
            
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    contador++;
                }
            }
            
            return contador;
        } catch (IOException e) {
            return -1;
        }
    }
    
    /**
     * Verifica si un archivo CSV tiene el formato esperado
     * @param archivo Ruta del archivo
     * @param encabezadoEsperado Encabezados que debería tener el archivo
     * @return true si el formato es correcto
     */
    public boolean verificarFormato(String archivo, String[] encabezadoEsperado) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String primeraLinea = br.readLine();
            
            if (primeraLinea == null) {
                return false;
            }
            
            String[] encabezadosArchivo = procesarLineaCSV(primeraLinea);
            
            if (encabezadosArchivo.length != encabezadoEsperado.length) {
                return false;
            }
            
            for (int i = 0; i < encabezadoEsperado.length; i++) {
                if (!encabezadosArchivo[i].equalsIgnoreCase(encabezadoEsperado[i])) {
                    return false;
                }
            }
            
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}