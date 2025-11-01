package es.tew.business;


import java.util.HashMap;
import java.util.Map;
import es.tew.model.Incidencia;

public interface EstadisticasService {
    
public HashMap<String,Integer> contIncidenciasPorEstado(); 
public Map<String,Integer> contIncidenciasPorCategoria(); 
public String tiempoMedioResolucion();
public Incidencia IncidenciaMasAntigua();
}
