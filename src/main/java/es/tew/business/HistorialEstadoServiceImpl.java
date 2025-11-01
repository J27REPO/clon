package es.tew.business;

import java.util.List;
import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.HistorialEstado;
import es.tew.persistence.HistorialEstadoDAO;

public class HistorialEstadoServiceImpl implements HistorialEstadoService {

    private HistorialEstadoDAO historialDAO = PersistenceFactory.getHistorialEstadosDAO();
    
    @Override
    public List<HistorialEstado> findByIncidenciaId(long incidenciaId) throws Exception {
        
        return historialDAO.findByIncidenciaId(incidenciaId);
    }
    @Override
    public void save(HistorialEstado historial) throws Exception {
        historialDAO.save(historial);
    }
    
}