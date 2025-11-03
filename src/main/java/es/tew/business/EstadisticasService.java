package es.tew.business;


import java.util.HashMap;
import java.util.Map;

import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;

public interface EstadisticasService {
    
public HashMap<String,Integer> contIncidenciasPorEstado() throws Exception; 
public Map<String,Integer> contIncidenciasPorCategoria() throws Exception; 
public String tiempoMedioResolucion() throws Exception;
Incidencia incidenciaPorHistorial(HistorialEstado historial) throws Exception;
public Incidencia historialMasAntiguo() throws Exception;
public String findLatestEstado(int incidenciaId);
}
