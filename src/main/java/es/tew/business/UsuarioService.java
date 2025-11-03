package es.tew.business;

import java.util.List;

import es.tew.model.Usuario;

public interface UsuarioService {
    List<Usuario> getUsuarios() throws Exception;
    int saveUsuario(Usuario Usuario) throws Exception;
    boolean UsuarioExiste(Usuario usuario) throws Exception;
    String generarcontraseña();
    List<Usuario> getTecnicos() throws Exception;
    public List<Usuario> findAll() throws Exception;
}
