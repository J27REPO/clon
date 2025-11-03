package es.tew.persistence;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
    estados.put("Abierta", 0);
    estados.put("En progreso", 0);
    estados.put("Pendiente de usuario", 0);
    estados.put("Cerrada", 0);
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
                ResultSet rs = stmt.executeQuery("SELECT INCIDENCIA,FECHA FROM HISTORIALESTADOS where Estado_Nuevo='Cerrada' ");
                List<HistorialEstado> Historial = new ArrayList<>();
                
                while (rs.next()) {
                    Historial.add(new HistorialEstado(rs.getInt("INCIDENCIA"), rs.getObject("FECHA",LocalDateTime.class)) );           
                }

                if(Historial.isEmpty()){
                    System.out.println("La lista de historial cerrado es nula.");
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
                     "SELECT INCIDENCIA,FECHA FROM HISTORIALESTADOS where Estado_Nuevo='Abierta' AND INCIDENCIA=?")) {

                pstmt.setInt(1, iterator.next().getIncidenciaId());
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
    if(Historial.isEmpty()){
        System.out.println("La lista de historial abierta es nula.");
    }
    return Historial;  
}

@Override
public HistorialEstado IncidenciaMasAntigua() {
    System.out.println("Buscando la incidencia más antigua pendiente...");
    List<HistorialEstado> abiertas = new ArrayList<>();
    // Usamos un Set para almacenar los IDs de las incidencias cerradas para un filtrado rápido
    Set<Integer> idsIncidenciasCerradas = new HashSet<>(); 

    try {
        Class.forName("org.hsqldb.jdbc.JDBCDriver");
        try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
             Statement stmt = con.createStatement()) {

            // 1. Obtener todos los registros de historial donde el estado fue 'Abierta'
            ResultSet rsAbiertas = stmt.executeQuery(
                "SELECT INCIDENCIA, FECHA,ESTADO_NUEVO FROM HISTORIALESTADOS WHERE ESTADO_NUEVO='Abierta'");
            while (rsAbiertas.next()) {
                abiertas.add(new HistorialEstado(
                    rsAbiertas.getInt("INCIDENCIA"),
                    rsAbiertas.getObject("FECHA", LocalDateTime.class),
                    rsAbiertas.getString("ESTADO_NUEVO")
                ));
            }

            // 2. Obtener los IDs de todas las incidencias que tienen un estado 'Cerrada'
            // Solo necesitamos el ID, no la fecha ni otros datos.
            ResultSet rsCerradas = stmt.executeQuery(
                "SELECT INCIDENCIA FROM HISTORIALESTADOS WHERE ESTADO_NUEVO='Cerrada'");
            
            while (rsCerradas.next()) {
                idsIncidenciasCerradas.add(rsCerradas.getInt("INCIDENCIA"));
            }
        }

        // --- INICIO DEL FILTRADO: EL CAMBIO CRUCIAL ---
        // Eliminar de la lista 'abiertas' cualquier elemento cuya ID 
        // esté presente en el Set de IDs cerradas.
        abiertas.removeIf(hist -> idsIncidenciasCerradas.contains(hist.getIncidenciaId()));
        // --- FIN DEL FILTRADO ---

        if (abiertas.isEmpty()) {
            System.out.println("No hay incidencias pendientes.");
            return null; // No hay incidencias pendientes
        }

        // 3. Ordenamos las incidencias *pendientes* por fecha para encontrar la más antigua.
        abiertas.sort(Comparator.comparing(HistorialEstado::getFecha));
        
        HistorialEstado masAntigua = abiertas.get(0);
        
        System.out.println("Incidencia más antigua pendiente: " + masAntigua.getIncidenciaId());
        return masAntigua; // La más antigua

    } catch (SQLException e) {
        e.printStackTrace();
        throw new RuntimeException(e);
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
        throw new RuntimeException(e);
    }
}

@Override
public HistorialEstado findLatestEstadoByIncidenciaIdInt(int incidenciaId) {
    HistorialEstado HistorialEstado = new HistorialEstado();
    String SQL = "SELECT FECHA,ESTADO_NUEVO FROM HISTORIALESTADOS " +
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
                     HistorialEstado.setFecha(rs.getObject("FECHA", LocalDateTime.class));
                     HistorialEstado.setEstadoNuevo(rs.getString("ESTADO_NUEVO"));
                     return HistorialEstado;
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