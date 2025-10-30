package es.tew.presentation;

import java.io.Serializable;

import es.tew.business.LoginService;
import es.tew.business.LoginServiceImpl;
import es.tew.model.Usuario;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("sesionController") // El nombre usado en login.xhtml
@SessionScoped
public class SesionController implements Serializable {

     
    private String dni;
    private String password;
    private transient LoginService loginService;

    private Usuario usuarioLogueado;

    @PostConstruct
    public void init() {
        loginService = new LoginServiceImpl();
    }

    

    
    public String login() {
        
        Usuario user = loginService.verifyUser(dni, password);

        if (user != null) {
            
            this.usuarioLogueado = user;
            this.dni = null;
            this.password = null;

            
            return "exitoLogin"; 
            
        } else {
            
            FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, 
                                                "Error de Login", 
                                                "DNI o contraseña incorrectos.");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            
            return null;  
        }
    }

     
    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        this.usuarioLogueado = null;
         
        return "exitoLogout"; 
    }

  
    
    public boolean isAutenticado() {
        return this.usuarioLogueado != null;
    }

    public boolean isAdmin() {
        return isAutenticado() && "Administrador".equals(this.usuarioLogueado.getRol());
    }

    public boolean isTecnico() {
        return isAutenticado() && "Tecnico".equals(this.usuarioLogueado.getRol());
    }

    public boolean isUsuario() {
        return isAutenticado() && "Usuario".equals(this.usuarioLogueado.getRol());
    }

    // --- Getters y Setters para el formulario ---

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Usuario getUsuarioLogueado() { return usuarioLogueado; }
}