package es.tew.persistence;
import java.util.HashMap;
import java.util.List;

import es.tew.model.HistorialEstado;
public interface HistorialDAO {
    
    List<HistorialEstado> HistorialEstadoCerrada();
    List<HistorialEstado> HistorialEstadoAbierta_C(List<HistorialEstado> h);
    HashMap<String, Integer> contarIncidenciasEstado();

}
