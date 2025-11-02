package es.tew.persistence;

import java.util.List;
import es.tew.model.Comentario;

public interface ComentarioDAO {
    
    void save(Comentario comentario);
    List<Comentario> findByIncidenciaId(long incidenciaId);
    
}