package es.tew.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.sql.DriverManager;
import java.security.Timestamp;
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
    @Override
    public List<HistorialEstado> findByIncidenciaId(long incidenciaId) {
        String SQL = "SELECT * FROM HISTORIALESTADOS " +
                     "WHERE INCIDENCIA = ? " +
                     "ORDER BY FECHA ASC";
        
        List<HistorialEstado> historial = new ArrayList<>();

        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                 
                pstmt.setLong(1, incidenciaId);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        HistorialEstado h = new HistorialEstado();
                        h.setId(rs.getInt("ID"));
                        h.setIncidenciaId(rs.getInt("INCIDENCIA"));
                        h.setFecha(rs.getObject("FECHA", LocalDateTime.class));
                        h.setEstadoAnterior(rs.getString("ESTADO_ANTERIOR"));
                        h.setEstadoNuevo(rs.getString("ESTADO_NUEVO"));
                        historial.add(h);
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
        return historial;
    }
        

@Override
public HashMap<String, Integer> contarIncidenciasEstado() {
    HashMap<String,Integer> estados= new HashMap<>();
    try {
        Class.forName("org.hsqldb.jdbc.JDBCDriver");
        try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
            Statement stmt = con.createStatement();) {
            ResultSet rs = stmt.executeQuery("SELECT HE.ESTADO_NUEVO, COUNT(*) AS total FROM HISTORIALESTADOS HE WHERE HE.FECHA = (SELECT MAX(FECHA) FROM HISTORIALESTADOS WHERE INCIDENCIA = HE.INCIDENCIA) GROUP BY HE.ESTADO_NUEVO" );
            
            while (rs.next()) {
                String estado = rs.getString("ESTADO_NUEVO");
                int total = rs.getInt("total");
                estados.put(estado, total);       
            }
            return estados;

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
public List<HistorialEstado> HistorialEstadoCerrada() {


        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                    Statement stmt = con.createStatement();) {
                ResultSet rs = stmt.executeQuery("SELECT INCIDENCIA,FECHA FROM HISTORIALESTADO where Estado_Nuevo='Cerrado' ");
                List<HistorialEstado> Historial = new ArrayList<>();
                
                while (rs.next()) {
                    Historial.add(new HistorialEstado(rs.getInt("INCIDENCIA"), rs.getObject("FECHA",LocalDateTime.class)) );           
                }
                return Historial;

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
public List<HistorialEstado> HistorialEstadoAbierta_C(List<HistorialEstado> h) {
    List<HistorialEstado> Historial = new ArrayList<>();
    Iterator<HistorialEstado> iterator = h.iterator();

    while(iterator.hasNext()) {
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(
                     "SELECT INCIDENCIA,FECHA FROM HISTORIALESTADO where Estado_Nuevo='Abierta' AND INCIDENCIA=?")) {

                pstmt.setInt(1, iterator.next().getId());
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {  // Hay que mover rs.next() para leer datos
                    Historial.add(new HistorialEstado(rs.getInt("INCIDENCIA"), rs.getObject("FECHA",LocalDateTime.class)));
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

    return Historial;  // <-- mover return fuera del while
}



    }
    

