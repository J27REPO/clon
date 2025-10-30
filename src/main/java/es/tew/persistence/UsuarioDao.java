package es.tew.persistence;

import es.tew.model.Usuario;

// Interfaz para el DAO de Usuarios
public interface UsuarioDao {

    /**
     * Busca un usuario por DNI y Contraseña.
     * @param dni El DNI del usuario.
     * @param password La contraseña.
     * @return Un objeto Usuario si se encuentra y la contraseña coincide, null en caso contrario.
     */
    Usuario findByDniAndPassword(String dni, String password);
    
    
}