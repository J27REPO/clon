package es.tew.persistence;

import es.tew.model.HistorialEstado;

public interface HistorialEstadoDAO {

    
    void save(HistorialEstado historial);

    
    String findLatestEstadoByIncidenciaId(long incidenciaId);
}