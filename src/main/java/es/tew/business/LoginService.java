package es.tew.business;

import java.util.Optional;
import es.tew.model.Usuario;

public interface LoginService {
    public Optional<Usuario> getUsuarioLogin(Usuario usuario) throws Exception;

}
