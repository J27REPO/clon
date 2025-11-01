package es.tew.persistence; // O persistence.impl

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import es.tew.model.Comentario;

public class ComentarioDAOImpl implements ComentarioDAO {

    @Override
    public void save(Comentario comentario) {
        String SQL = "INSERT INTO COMENTARIOS (INCIDENCIA, AUTOR, FECHA, MENSAJE) VALUES (?, ?, ?, ?)";
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                 
                pstmt.setInt(1, comentario.getIncidenciaId());
                pstmt.setString(2, comentario.getAutor().getDni());  
                pstmt.setObject(3, comentario.getFecha());
                pstmt.setString(4, comentario.getTexto());  
                
                pstmt.executeUpdate();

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
    public List<Comentario> findByIncidenciaId(long incidenciaId) {
        String SQL = "SELECT * FROM COMENTARIOS WHERE INCIDENCIA = ? ORDER BY FECHA ASC";
        List<Comentario> comentarios = new ArrayList<>();
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                 
                pstmt.setLong(1, incidenciaId);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        Comentario com = new Comentario();
                        com.setId(rs.getInt("ID"));
                        com.setIncidenciaId(rs.getInt("INCIDENCIA"));
                        com.setFecha(rs.getObject("FECHA", LocalDateTime.class));
                        com.setTexto(rs.getString("MENSAJE"));  
                        
                         
                        com.setAutorDni(rs.getString("AUTOR")); 
                        
                        comentarios.add(com);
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
        return comentarios;
    }
}