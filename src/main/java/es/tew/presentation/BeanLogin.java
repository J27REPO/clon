package es.tew.presentation;

import java.io.Serializable;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;
import es.tew.business.UsuarioService;
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;


@Named("BeanLogin") 
@SessionScoped
public class BeanLogin implements Serializable {

    private final UsuarioService userService = ServiceFactory.getUsuarioService();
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
        try {
            Optional<Usuario> fromService = userService.getUsuarioLogin(user);
            if (fromService.isEmpty()) {
                FacesContext jsfCtx = FacesContext.getCurrentInstance();
                ResourceBundle bundle = jsfCtx.getApplication().getResourceBundle(jsfCtx, "msgs");
                FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_WARN, bundle.getString("login_error"), null);
                jsfCtx.addMessage(null, msg);
                return "error";
            }
            user = fromService.get();
            Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
            session.put("LOGGEDIN_USER", user);
            return "exito";
        } catch (Exception e) {
            return "error";
        }
    }

    public String logout() {
        try {
            Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
            session.put("LOGGEDIN_USER", null);
            return "exitoLogout";
        } catch (Exception e) {
            return "error";
        }
    }

    public boolean isLogged() {
        Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
        return session.getOrDefault("LOGGEDIN_USER", null) != null;
    }

    public boolean isAdmin() {
        return isLogged() && "Administrador".equals(user.getRol());
    }

    public boolean isTecnico() {
        return isLogged() && "Tecnico".equals(user.getRol());
    }

    public boolean isUsuario() {
        // Se puede deducir, o comprobar la cadena si hay más roles
        return isLogged() && "Usuario".equals(user.getRol()); 
    }
}