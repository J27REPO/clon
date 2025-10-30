package es.tew.persistence;

public class PersistenceFactory {
    public static UsuarioDao getUsuarioDao() {
        return new UsuarioDaoImpl();
    }
}
