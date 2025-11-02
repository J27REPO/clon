package es.tew.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.DriverManager;

import java.sql.Connection;

import es.tew.model.HistorialEstado;

public class HistorialEstadoDAOImpl implements HistorialEstadoDAO {

    @Override
    public void save(HistorialEstado historial) {
        String SQL = "INSERT INTO HISTORIALESTADOS (INCIDENCIA, FECHA, ESTADO_ANTERIOR, ESTADO_NUEVO) VALUES (?, ?, ?, ?)";
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                 
                pstmt.setInt(1, historial.getIncidenciaId());
                pstmt.setObject(2, historial.getFecha()); // setObject para LocalDateTime
                pstmt.setString(3, historial.getEstadoAnterior());
                pstmt.setString(4, historial.getEstadoNuevo());
                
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
    public String findLatestEstadoByIncidenciaId(long incidenciaId) {
        String SQL = "SELECT ESTADO_NUEVO FROM HISTORIALESTADOS " +
                     "WHERE INCIDENCIA = ? " +
                     "ORDER BY FECHA DESC " +
                     "LIMIT 1";
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                 
                pstmt.setLong(1, incidenciaId);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return rs.getString("ESTADO_NUEVO");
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
    }
    

