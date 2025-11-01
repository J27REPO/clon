package es.tew.business;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.sql.Connection;


import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.Usuario;


public class UsuarioServiceImpl implements UsuarioService {

    @Override
    public List<Usuario> getUsuarios() {
        return PersistenceFactory.getUsuarioDAO().getUsuarios();
       
    }

    @Override
    public int saveUsuario(Usuario Usuario) {
        return PersistenceFactory.getUsuarioDAO().saveUsuario(Usuario);
        
    }

    @Override
    public boolean UsuarioExiste(Usuario usuario) {
        return PersistenceFactory.getUsuarioDAO().UsuarioExiste(usuario);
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
    public List<Usuario> getTecnicos() {
        
        return PersistenceFactory.getUsuarioDAO().getTecnicos(); 
    }
   
    

    
}
