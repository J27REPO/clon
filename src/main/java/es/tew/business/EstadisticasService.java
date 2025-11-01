package es.tew.business;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

public interface EstadisticasService {
    
public HashMap<String,Integer> contIncidenciasPorEstado(); 
public Map<String,Integer> contIncidenciasPorCategoria(); 
public Timestamp tiempoMedioResolucion();
}
