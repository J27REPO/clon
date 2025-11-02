package es.tew.business;

import java.util.List;
import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.Comentario;
import es.tew.model.Usuario;
import es.tew.persistence.ComentarioDAO;
import es.tew.persistence.UsuarioDAO;

public class ComentarioServiceImpl implements ComentarioService {

    private ComentarioDAO comentarioDAO = PersistenceFactory.getComentarioDAO();
    private UsuarioDAO usuarioDAO = PersistenceFactory.getUsuarioDAO();

    @Override
    public void save(Comentario comentario) throws Exception {
        
        
        if (comentario == null) {
            throw new Exception("El comentario no puede ser nulo");
        }
        if (comentario.getIncidenciaId() <= 0) {
            throw new Exception("El ID de la incidencia no es válido");
        }
        if (comentario.getTexto() == null || comentario.getTexto().trim().isEmpty()) {
            throw new Exception("El texto del comentario no puede estar vacío");
        }
        
       
        try {
            comentarioDAO.save(comentario);
        } catch (Exception e) {
            throw new Exception("Error al guardar el comentario: " + e.getMessage());
        }
    }

    @Override
    public List<Comentario> findByIncidenciaId(long incidenciaId) throws Exception {
        
        try {
            List<Comentario> comentariosPlanos = comentarioDAO.findByIncidenciaId(incidenciaId);
            
            for (Comentario com : comentariosPlanos) {
                if (com.getAutorDni() != null) {
                    Usuario autor = usuarioDAO.findByDni(com.getAutorDni());
                    com.setAutor(autor);
                }
            }
            
            return comentariosPlanos;
            
        } catch (Exception e) {
            throw new Exception("Error al recuperar los comentarios: " + e.getMessage());
        }
    }
}