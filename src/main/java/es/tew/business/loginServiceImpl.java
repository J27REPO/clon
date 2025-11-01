package es.tew.business;

import java.util.Optional;

import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.Usuario;


public class loginServiceImpl implements LoginService{

public Optional<Usuario> getUsuarioLogin(Usuario usuario) {

    return PersistenceFactory.getUsuarioDAO().getUsuarioLogin(usuario);

}
}
