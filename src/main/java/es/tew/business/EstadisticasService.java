package es.tew.business;


import java.util.HashMap;
import java.util.Map;
import es.tew.model.Incidencia;

public interface EstadisticasService {
    
public HashMap<String,Integer> contIncidenciasPorEstado() throws Exception; 
public Map<String,Integer> contIncidenciasPorCategoria() throws Exception; 
public String tiempoMedioResolucion() throws Exception;
public Incidencia IncidenciaMasAntigua() throws Exception;
}
