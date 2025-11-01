package es.tew.presentation;

import java.io.Serializable;
import java.util.List;

import es.tew.business.UsuarioService;
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.Usuario;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("BeanUsuarios")
@SessionScoped
public class BeanUsuarios implements Serializable{

 private final UsuarioService UsuarioService = ServiceFactory.getUsuarioService();


 private List<Usuario> usuarios;
 private Usuario usuario;


    @PostConstruct
    public void init() {
        // Se ejecuta automáticamente al crear el bean en sesión
        listado();
        usuario = new Usuario(); 
    }

 public String listado() {
    
    try {
        usuarios = UsuarioService.getUsuarios();
        return "exito";
    } catch (Exception e) {
        return null;
    }



}

public String salva() {
    try {

        if (UsuarioService.UsuarioExiste(usuario)) {
            return null;
        } else {
            usuario.setPassword(UsuarioService.generarcontraseña());
            UsuarioService.saveUsuario(usuario);
        }
        //usuario=new Usuario();
        listado();
        return null;
    } catch (Exception e) {
        return null;
    }

}
public String limpiar() {
    usuario=new Usuario();
    return "limpiar";

}


public UsuarioService getUsuarioService() {
    return UsuarioService;
}

public List<Usuario> getUsuarios() {
    return usuarios;
}

public void setUsuarios(List<Usuario> usuarios) {
    this.usuarios = usuarios;
}

public Usuario getUsuario() {
    return usuario;
}

public void setUsuario(Usuario usuario) {
    this.usuario = usuario;
}



}
