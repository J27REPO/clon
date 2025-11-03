package es.tew.presentation;

import java.io.Serializable;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;
import es.tew.business.LoginService;
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;


@Named("BeanLogin") 
@SessionScoped
public class BeanLogin implements Serializable {

    
    private final LoginService userService = ServiceFactory.getLoginService();
    private Usuario user = new Usuario();

    public Usuario getUser() {
        return user;
    }

    public void setUser(Usuario user) {
        this.user = user;
    }

    public void iniciaUser() {
        user = new Usuario();
    }

    public String login() {
        FacesContext jsfCtx = FacesContext.getCurrentInstance();
        ResourceBundle bundle = jsfCtx.getApplication().getResourceBundle(jsfCtx, "msgs");
        FacesMessage msg ;
               try {
 
            Optional<Usuario> fromService = userService.getUsuarioLogin(user);
            if (fromService.isEmpty()) {
                msg = new FacesMessage(FacesMessage.SEVERITY_WARN, bundle.getString("error_login"), null);
                jsfCtx.addMessage(null, msg);
                return "errorLogin";
            }
            
            Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
            fromService.get().setPassword("");
            session.put("LOGGEDIN_USER", fromService.get());
            
            iniciaUser();
            return fromService.get().getRol();
        } catch (Exception e) {
            return "errorLogin";

        }
    }

    public String logout() {
        try {
            Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
            session.remove("LOGGEDIN_USER");
            iniciaUser();
            return "exitoLogout";
        } catch (Exception e) {
            return "error";
        }
    }

    public boolean isLogged() {
        return getSessionUser() != null;
    }
    private Usuario getSessionUser() {
        Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
        return (Usuario) session.get("LOGGEDIN_USER");
    }
    public boolean isAdmin() {
        Usuario u = getSessionUser();
        return u != null && "Administrador".equals(u.getRol());
    }

    public boolean isTecnico() {
        Usuario u = getSessionUser();
        return u != null && "Tecnico".equals(u.getRol());
    }

    public boolean isUsuario() {
        Usuario u = getSessionUser();
        return u != null && "Usuario".equals(u.getRol());
    }
}