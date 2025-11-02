package es.tew.business;

import java.util.Optional;

import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.Usuario;


public class loginServiceImpl implements LoginService{

public Optional<Usuario> getUsuarioLogin(Usuario usuario) throws Exception {

    if (usuario == null) {
        throw new Exception("Datos de usuario nulos");
    }
    if (usuario.getDni() == null || usuario.getDni().trim().isEmpty()) {
        throw new Exception("El DNI no puede estar vacío");
    }
    if (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
        throw new Exception("La contraseña no puede estar vacía");
    }

    try {
        return PersistenceFactory.getUsuarioDAO().getUsuarioLogin(usuario);
    } catch (Exception e) {
        throw new Exception("Error al intentar validar el login: " + e.getMessage());
    }
}
}