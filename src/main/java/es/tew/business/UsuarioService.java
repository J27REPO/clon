package es.tew.business;

import java.util.List;

import es.tew.model.Usuario;

public interface UsuarioService {
    List<Usuario> getUsuarios();
    int saveUsuario(Usuario Usuario);
    boolean UsuarioExiste(Usuario usuario);
    String generarcontraseña();
    List<Usuario> getTecnicos();
}
