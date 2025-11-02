package es.tew.business;

import java.util.List;
import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.HistorialEstado;
import es.tew.persistence.HistorialEstadoDAO;

public class HistorialEstadoServiceImpl implements HistorialEstadoService {

    private HistorialEstadoDAO historialDAO = PersistenceFactory.getHistorialEstadosDAO();
    
    @Override
    public List<HistorialEstado> findByIncidenciaId(long incidenciaId) throws Exception {
        
        if (incidenciaId <= 0) {
            throw new Exception("El ID de la incidencia no es válido");
        }
        
        try {
            return historialDAO.findByIncidenciaId(incidenciaId);
        } catch (Exception e) {
            throw new Exception("Error al recuperar el historial: " + e.getMessage());
        }
    }
    
    @Override
    public void save(HistorialEstado historial) throws Exception {
        
        if (historial == null) {
            throw new Exception("El objeto historial no puede ser nulo");
        }
        if (historial.getIncidenciaId() <= 0) {
            throw new Exception("El ID de la incidencia en el historial no es válido");
        }
        if (historial.getEstadoNuevo() == null || historial.getEstadoNuevo().trim().isEmpty()) {
            throw new Exception("El estado nuevo no puede estar vacío");
        }
        
        try {
            historialDAO.save(historial);
        } catch (Exception e) {
            throw new Exception("Error al guardar el historial: " + e.getMessage());
        }
    }

    @Override
    public HistorialEstado findLatestEstadoByIncidenciaIdInt(int id) {

        return PersistenceFactory.getHistorialEstadosDAO().findLatestEstadoByIncidenciaIdInt(id);
    }
    
}