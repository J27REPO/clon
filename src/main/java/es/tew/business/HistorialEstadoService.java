package es.tew.business;

import java.util.List;
import es.tew.model.HistorialEstado;

public interface HistorialEstadoService {
    
    List<HistorialEstado> findByIncidenciaId(long incidenciaId) throws Exception;
    void save(HistorialEstado historial) throws Exception;
    HistorialEstado findLatestEstadoByIncidenciaIdInt(int id);
 
}