package es.tew.persistence;

import java.util.List;
import java.util.Optional;

import es.tew.model.Usuario;

public interface UsuarioDAO {
    int saveUsuario(Usuario alumno);
    List<Usuario> getUsuarios();
    boolean UsuarioExiste(Usuario usuario);
    Optional<Usuario> getUsuarioLogin(Usuario loginUsuario);
    Usuario findTecnicoConMenosIncidencias();
    Usuario findByDni(String dni);
    List<Usuario> getTecnicos();
}
