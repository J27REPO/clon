package es.tew.persistence;

import java.util.Map;
import java.util.List;

import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;


public interface IncidenciaDAO {
    Incidencia saveIncidencia(Incidencia incidencia);
    Incidencia findById(Long id);
    List<Incidencia> findAll();
    List<Incidencia> findByTecnicoDni(String tecnicoDni);
    List<Incidencia> findBySolicitanteDni(String solicitanteDni);
    Map<String, Integer> incidenciasCategoria();
    void update(Incidencia incidencia);
    public Incidencia findByIncidencia(HistorialEstado he);
    public List<Incidencia> findFiltered(String dniEmpleado, String estado);
}