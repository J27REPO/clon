package es.tew.business;


import java.util.List;
import java.util.Random;



import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.Usuario;


public class UsuarioServiceImpl implements UsuarioService {

    @Override
    public List<Usuario> getUsuarios() throws Exception {
        try {
            return PersistenceFactory.getUsuarioDAO().getUsuarios();
        } catch (Exception e) {
            throw new Exception("Error al obtener la lista de usuarios: " + e.getMessage());
        }
        
    }

    @Override
    public int saveUsuario(Usuario Usuario) throws Exception {
        
        if (Usuario == null) {
            throw new Exception("El usuario no puede ser nulo");
        }
        if (Usuario.getDni() == null || Usuario.getDni().trim().isEmpty()) {
            throw new Exception("El DNI del usuario no puede estar vacío");
        }
        if (Usuario.getNombre() == null || Usuario.getNombre().trim().isEmpty()) {
            throw new Exception("El nombre del usuario no puede estar vacío");
        }
        if (Usuario.getApellidos() == null || Usuario.getApellidos().trim().isEmpty()) {
            throw new Exception("Los apellidos del usuario no pueden estar vacíos");
        }
        if (Usuario.getRol() == null || Usuario.getRol().trim().isEmpty()) {
            throw new Exception("El rol del usuario no puede estar vacío");
        }
        if (Usuario.getPassword() == null || Usuario.getPassword().trim().isEmpty()) {
            throw new Exception("La contraseña del usuario no puede estar vacía");
        }
        
        try {
            return PersistenceFactory.getUsuarioDAO().saveUsuario(Usuario);
        } catch (Exception e) {
            throw new Exception("Error al guardar el usuario: " + e.getMessage());
        }
        
    }

    @Override
    public boolean UsuarioExiste(Usuario usuario) throws Exception {
        
        if (usuario == null) {
            throw new Exception("El usuario no puede ser nulo");
        }
        if (usuario.getDni() == null || usuario.getDni().trim().isEmpty()) {
            throw new Exception("El DNI del usuario no puede estar vacío");
        }
        
        try {
            return PersistenceFactory.getUsuarioDAO().UsuarioExiste(usuario);
        } catch (Exception e) {
            throw new Exception("Error al comprobar la existencia del usuario: " + e.getMessage());
        }
    }

    @Override
    public String generarcontraseña(){
        String letras = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        Random random = new Random();
        StringBuilder contrasena = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(letras.length());
            contrasena.append(letras.charAt(index));
        }

        return contrasena.toString();


    }
    @Override
    public List<Usuario> getTecnicos() throws Exception {
        
        try {
            return PersistenceFactory.getUsuarioDAO().getTecnicos(); 
        } catch (Exception e) {
            throw new Exception("Error al obtener la lista de técnicos: " + e.getMessage());
        }
        
    }

    @Override
    public List<Usuario> findAll() throws Exception {
        return this.getUsuarios();        
    }
    
    

    
}