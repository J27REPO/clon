package es.tew.infraestructure;

import es.tew.business.UsuarioServiceImpl;
import es.tew.business.IncidenciaService;
import es.tew.business.IncidenciaServiceImpl;
import es.tew.business.UsuarioService;

public class ServiceFactory {
    public static UsuarioService getUsuarioService() {
        return new UsuarioServiceImpl();
    }
    public static IncidenciaService getIncidenciaService() {
        return new IncidenciaServiceImpl();
    }
}
