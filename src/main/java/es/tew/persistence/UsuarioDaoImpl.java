package es.tew.persistence;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import es.tew.model.Usuario;

public class UsuarioDAOImpl implements UsuarioDAO{

    @Override
    public int saveUsuario(Usuario usuario) {
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");

 PreparedStatement pstmt = con.prepareStatement(
                 "INSERT INTO USUARIOS (DNI, PASSWD, ROL, NOMBRE,APELLIDOS) VALUES (?, ?, ?, ?,?)")) {

            pstmt.setString(1, usuario.getDni());
            pstmt.setString(2, usuario.getPassword());
            pstmt.setString(3, usuario.getRol());
            pstmt.setString(4, usuario.getNombre());
            pstmt.setString(5, usuario.getApellidos());
            

            int resultado = pstmt.executeUpdate();
            return resultado;

            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
            
        }
       

    }

    @Override
    public List<Usuario>getUsuarios(){
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                    Statement stmt = con.createStatement();) {
                ResultSet rs = stmt.executeQuery("SELECT DNI, ROL, NOMBRE,APELLIDOS FROM USUARIOS");
                List<Usuario> usuarios = new ArrayList<>();
                while (rs.next()) {
                    usuarios.add(new Usuario(rs.getString("DNI"), rs.getString("ROL"), rs.getString("Nombre"),
                            rs.getString("APELLIDOS") ));              
                        }
                return usuarios;
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
            
        }
    }
    @Override
    public boolean UsuarioExiste(Usuario usuario) {
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
            PreparedStatement pstmt = con.prepareStatement(
                "SELECT DNI FROM USUARIOS WHERE DNI = ?")) {

       pstmt.setString(1, usuario.getDni());

       try (ResultSet rs = pstmt.executeQuery()) {
           // Si rs.next() devuelve true → existe al menos un registro
           return rs.next();
       }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
            
        }
    }

    public Optional<Usuario> getUsuarioLogin(Usuario loginUsuario){
        if(loginUsuario==null || loginUsuario.getDni()==null || loginUsuario.getPassword()==null) {
            return Optional.empty();
        }
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
            PreparedStatement pstmt = con.prepareStatement(
                "Select DNI,ROL,NOMBRE,APELLIDOS from USUARIOS where DNI=? and PASSWD=? ")) {
                    pstmt.setString(1, loginUsuario.getDni());
                    pstmt.setString(2, loginUsuario.getPassword());
                    ResultSet rs = pstmt.executeQuery();
                    if (rs.next()) {
                        Usuario u = new Usuario();
                        u.setDni(rs.getString("DNI"));
                        u.setRol(rs.getString("ROL"));
                        u.setNombre(rs.getString("NOMBRE"));
                        u.setApellidos(rs.getString("APELLIDOS"));
                        return Optional.of(u);
            } }
            catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
            
        }
        return Optional.empty();


    }

    @Override
    public Usuario findTecnicoConMenosIncidencias() {
        String dniTecnico = null;
        
        String SQL = "SELECT U.DNI FROM USUARIOS U " +
                     "WHERE U.ROL = 'Tecnico' " +
                     "ORDER BY ( " +
                     "    SELECT COUNT(*) FROM INCIDENCIAS I " +
                     "    WHERE I.TECNICO = U.DNI " +
                     ") ASC " +
                     "LIMIT 1";
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(SQL)) {
                
                if (rs.next()) {
                    dniTecnico = rs.getString("DNI");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        
        if (dniTecnico == null) {
            return null;  
        }
        
        
        return this.findByDni(dniTecnico); 
    }

    
    @Override
    public Usuario findByDni(String dni) {
        if (dni == null) {
            return null;
        }
        
        String SQL = "Select DNI,ROL,NOMBRE,APELLIDOS from USUARIOS where DNI = ?";
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                 
                pstmt.setString(1, dni);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        Usuario u = new Usuario();
                        u.setDni(rs.getString("DNI"));
                        u.setRol(rs.getString("ROL"));
                        u.setNombre(rs.getString("NOMBRE"));
                        u.setApellidos(rs.getString("APELLIDOS"));
                        return u;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return null;  
    }

    @Override
    public List<Usuario> getTecnicos() {
        String SQL = "SELECT DNI, ROL, NOMBRE, APELLIDOS FROM USUARIOS WHERE ROL = 'Tecnico'";
        List<Usuario> tecnicos = new ArrayList<>();
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(SQL)) {
                 
                while (rs.next()) {
                    Usuario u = new Usuario();
                    u.setDni(rs.getString("DNI"));
                    u.setRol(rs.getString("ROL"));
                    u.setNombre(rs.getString("NOMBRE"));
                    u.setApellidos(rs.getString("APELLIDOS"));
                    tecnicos.add(u);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return tecnicos;
    }
    }

    

