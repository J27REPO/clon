package es.tew.infraestructure;
import es.tew.persistence.IncidenciaDAO;
import es.tew.persistence.IncidenciaDAOImpl;
import es.tew.persistence.UsuarioDAO;
import es.tew.persistence.UsuarioDaoImpl;

public class PersistenceFactory {
    
public static UsuarioDAO getUsuarioDAO() {
    return new UsuarioDaoImpl();
}
public static IncidenciaDAO getIncidenciaDAO() {
        return new IncidenciaDAOImpl();
    }
    
}