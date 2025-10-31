package es.tew.infraestructure;

import es.tew.business.UsuarioServiceImpl;
import es.tew.business.UsuarioService;

public class ServiceFactory {
    public static UsuarioService getUsuarioService() {
        return new UsuarioServiceImpl();
    }
}
