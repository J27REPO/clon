package es.tew.infraestructure;
import es.tew.persistence.ComentarioDAO;
import es.tew.persistence.ComentarioDAOImpl;
import es.tew.persistence.HistorialEstadoDAO;
import es.tew.persistence.HistorialEstadoDAOImpl;
import es.tew.persistence.IncidenciaDAO;
import es.tew.persistence.IncidenciaDAOImpl;
import es.tew.persistence.UsuarioDAO;
import es.tew.persistence.UsuarioDAOImpl;

public class PersistenceFactory {
    

public static IncidenciaDAO getIncidenciaDAO() {
        return new IncidenciaDAOImpl();
    }
    public static UsuarioDAO getUsuarioDAO() {
        return new UsuarioDAOImpl();
    }
    public static HistorialEstadoDAO getHistorialEstadosDAO() {
        return new HistorialEstadoDAOImpl();
    }
    public static ComentarioDAO getComentarioDAO() {
        return new ComentarioDAOImpl();
    }
    
}