package es.tew.business;

import java.util.List;
import es.tew.model.Comentario;

public interface ComentarioService {
    
    void save(Comentario comentario) throws Exception;
    List<Comentario> findByIncidenciaId(long incidenciaId) throws Exception;
    
}