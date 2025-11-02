package es.tew.persistence;

import java.util.HashMap;
import java.util.List; // ¡Añadir import!
import es.tew.model.HistorialEstado;


public interface HistorialEstadoDAO {

    void save(HistorialEstado historial);

    String findLatestEstadoByIncidenciaId(long incidenciaId);
    
    /**
     * MÉTODO AÑADIDO:
     * Busca TODO el historial de estados de una incidencia,
     * ordenado por fecha.
     */
    List<HistorialEstado> findByIncidenciaId(long incidenciaId);
        List<HistorialEstado> HistorialEstadoCerrada();
    List<HistorialEstado> HistorialEstadoAbierta_C(List<HistorialEstado> h);
    HashMap<String, Integer> contarIncidenciasEstado();
    HistorialEstado IncidenciaMasAntigua();

    HistorialEstado findLatestEstadoByIncidenciaIdInt(int incidenciaId);
}