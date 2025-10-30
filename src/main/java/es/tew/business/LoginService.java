package es.tew.business;

import es.tew.model.Usuario;

public interface LoginService {
    
    /**
     * Valida al usuario.
     * @param dni DNI.
     * @param password Contraseña.
     * @return El objeto Usuario si es válido, null si no.
     */
    Usuario verifyUser(String dni, String password);
}