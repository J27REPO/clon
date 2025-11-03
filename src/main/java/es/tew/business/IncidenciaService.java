package es.tew.business;

import java.util.List;
import java.util.Optional;

import es.tew.model.Incidencia;
import es.tew.model.Usuario;

public interface IncidenciaService {
    
    Incidencia crearNuevaIncidencia(Incidencia incidencia, Usuario solicitante) throws Exception;
    List<Incidencia> listarIncidenciasPorUsuario(Usuario usuario) throws Exception;
    Optional<Incidencia> findById(Long id) throws Exception;
    void updateIncidencia(Incidencia incidencia) throws Exception;
    List<Incidencia> findFiltered(String dniEmpleado, String estado) throws Exception;
    public List<Incidencia> findAll() throws Exception;
}
