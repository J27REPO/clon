package es.tew.business;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.HistorialEstado;  
import es.tew.model.Incidencia;
import es.tew.model.Usuario;
import es.tew.persistence.HistorialEstadoDAO;  
import es.tew.persistence.IncidenciaDAO;
import es.tew.persistence.UsuarioDAO;


public class IncidenciaServiceImpl implements IncidenciaService {

    private IncidenciaDAO incidenciaDAO = PersistenceFactory.getIncidenciaDAO();
    private UsuarioDAO usuarioDAO = PersistenceFactory.getUsuarioDAO();
    private HistorialEstadoDAO historialDAO = PersistenceFactory.getHistorialEstadosDAO(); // Nuevo

    @Override
    public Optional<Incidencia> findById(Long id) {
        
        Incidencia inc = incidenciaDAO.findById(id);
        
        if (inc != null) {
            hydrateIncidencia(inc);
            return Optional.of(inc);
        }
        return Optional.empty();
    }

    @Override
    public List<Incidencia> listarIncidenciasPorUsuario(Usuario usuario) throws Exception {
        if (usuario == null) {
            return new ArrayList<>();
        }

        List<Incidencia> incidenciasPlanas;

        
        switch (usuario.getRol()) {
            case "Administrador":
                incidenciasPlanas = incidenciaDAO.findAll(); 
                break;
            case "Tecnico":
                incidenciasPlanas = incidenciaDAO.findByTecnicoDni(usuario.getDni()); 
                break;
            case "Usuario":
            default:
                incidenciasPlanas = incidenciaDAO.findBySolicitanteDni(usuario.getDni()); 
                break;
        }
        
        
        for (Incidencia inc : incidenciasPlanas) {
            hydrateIncidencia(inc);
        }
        
        return incidenciasPlanas;
    }

  
    @Override
    public Incidencia crearNuevaIncidencia(Incidencia incidencia, Usuario solicitante) throws Exception {
        
        incidencia.setFechaCreacion(LocalDateTime.now());
        incidencia.setSolicitante(solicitante);

        Usuario tecnicoAsignado = usuarioDAO.findTecnicoConMenosIncidencias(); 
        if (tecnicoAsignado == null) {
            throw new Exception("No hay técnicos disponibles para asignar la incidencia.");
        }
        incidencia.setTecnico(tecnicoAsignado);
        
        Incidencia incidenciaGuardada = incidenciaDAO.saveIncidencia(incidencia);
        
        HistorialEstado historial = new HistorialEstado();
        historial.setIncidenciaId(incidenciaGuardada.getId());
        historial.setFecha(incidenciaGuardada.getFechaCreacion());  
        historial.setEstadoAnterior(null);  
        historial.setEstadoNuevo("Abierta"); 
        
        historialDAO.save(historial);  
        
        incidenciaGuardada.setEstado("Abierta");
        
        return incidenciaGuardada;
    }
    @Override
    public void updateIncidencia(Incidencia incidencia) throws Exception {

        incidenciaDAO.update(incidencia);
    }
 
    private void hydrateIncidencia(Incidencia inc) {
        
        
        if (inc.getSolicitanteDni() != null) {
            Usuario solicitante = usuarioDAO.findByDni(inc.getSolicitanteDni());
            inc.setSolicitante(solicitante);
        }
        
        
        if (inc.getTecnicoDni() != null) {
            Usuario tecnico = usuarioDAO.findByDni(inc.getTecnicoDni());
            inc.setTecnico(tecnico);
        }
        
         
        String estadoActual = historialDAO.findLatestEstadoByIncidenciaId(inc.getId());
        inc.setEstado(estadoActual);
    }
}