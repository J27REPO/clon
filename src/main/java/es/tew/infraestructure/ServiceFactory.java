package es.tew.infraestructure;

import es.tew.business.loginServiceImpl;
import es.tew.business.ComentarioService;
import es.tew.business.ComentarioServiceImpl;
import es.tew.business.EstadisticasService;
import es.tew.business.EstadisticasServiceImpl;
import es.tew.business.HistorialEstadoService;
import es.tew.business.HistorialEstadoServiceImpl;
import es.tew.business.IncidenciaService;
import es.tew.business.IncidenciaServiceImpl;
import es.tew.business.LoginService;
import es.tew.business.UsuarioService;
import es.tew.business.UsuarioServiceImpl;

public class ServiceFactory {
    public static LoginService getLoginService() {
        return new loginServiceImpl();
    }
    public static IncidenciaService getIncidenciaService() {
        return new IncidenciaServiceImpl();
    }
    public static UsuarioService getUsuarioService() {
        return new UsuarioServiceImpl();
    }
    public static ComentarioService getComentarioService() {
        return new ComentarioServiceImpl();
    }
    
    public static HistorialEstadoService getHistorialEstadoService() {
        return new HistorialEstadoServiceImpl();
        
    }
    public static EstadisticasService getEstadisticasService() {
        return new EstadisticasServiceImpl();
    }
}
