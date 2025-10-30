package es.tew.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException; // Es mejor ser específico

import es.tew.model.Usuario;

public class UsuarioDaoImpl implements UsuarioDao {
    // Los datos de conexión son correctos para HSQLDB standalone
    private static final String URL = "jdbc:hsqldb:hsql://localhost/localDB";
    private static final String USER = "SA";
    private static final String PASSWORD = "";

    @Override
    public Usuario findByDniAndPassword(String dni, String password) {
        
        String SQL = "SELECT * FROM USUARIOS WHERE DNI = ? AND PASSWD = ?";

        try {
            Class.forName("org.hsqldb.jdbcDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver de HSQLDB", e);
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(SQL)) {
            
            stmt.setString(1, dni);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setDni(rs.getString("DNI"));
                    usuario.setNombre(rs.getString("NOMBRE"));
                    usuario.setApellidos(rs.getString("APELLIDOS"));
                    usuario.setPassword(rs.getString("PASSWD"));
                    usuario.setRol(rs.getString("ROL"));
                    
                    return usuario; 
                }
            }
        } catch (SQLException e) {
             
            e.printStackTrace();  
            throw new RuntimeException("Error al consultar la base de datos", e);
        }
        
         
        return null; 
    }
}