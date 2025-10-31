package es.tew.business;

import java.util.Optional;
import es.tew.model.Usuario;

public interface UsuarioService {
    public Optional<Usuario> getUsuarioLogin(Usuario usuario);

}
