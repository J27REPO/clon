package es.tew.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;
// Ya no importa Usuario

public class IncidenciaDAOImpl implements IncidenciaDAO {

    @Override
    public Incidencia saveIncidencia(Incidencia incidencia) {
        
        // CORREGIDO: Quitado ESTADO del INSERT
        String SQL_INSERT = "INSERT INTO INCIDENCIAS (TITULO, DESCRIPCION, FECHA_CREACION, CATEGORIA, SOLICITANTE, TECNICO) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";
                            
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

                pstmt.setString(1, incidencia.getTitulo());
                pstmt.setString(2, incidencia.getDescripcion());
                pstmt.setObject(3, incidencia.getFechaCreacion()); 
                pstmt.setString(4, incidencia.getCategoria());
                pstmt.setString(5, incidencia.getSolicitante().getDni());  
                pstmt.setString(6, incidencia.getTecnico().getDni()); 
                

                int resultado = pstmt.executeUpdate();
                
                if (resultado == 0) {
                    throw new SQLException("La creación de la incidencia falló, ninguna fila afectada.");
                }

                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        incidencia.setId(generatedKeys.getInt(1));
                    } else {
                        throw new SQLException("Fallo al crear la incidencia, no se obtuvo ID.");
                    }
                }
                
                return incidencia;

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
    public Incidencia findById(Long id) {
        String SQL = "SELECT * FROM INCIDENCIAS WHERE ID = ?";
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                pstmt.setLong(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return buildIncidenciaFromResultSet(rs);
                    }
                }
            } catch (SQLException e) { e.printStackTrace(); throw new RuntimeException(e); }
        } catch (ClassNotFoundException e) { e.printStackTrace(); throw new RuntimeException(e); }
        return null; 
    }

    @Override
    public List<Incidencia> findAll() {
        String SQL = "SELECT * FROM INCIDENCIAS ORDER BY FECHA_CREACION ASC";
        List<Incidencia> incidencias = new ArrayList<>();
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(SQL)) {
                while (rs.next()) {
                    incidencias.add(buildIncidenciaFromResultSet(rs));
                }
            } catch (SQLException e) { e.printStackTrace(); throw new RuntimeException(e); }
        } catch (ClassNotFoundException e) { e.printStackTrace(); throw new RuntimeException(e); }
        return incidencias;
    }

    @Override
    public List<Incidencia> findByTecnicoDni(String tecnicoDni) {
        String SQL = "SELECT * FROM INCIDENCIAS WHERE TECNICO = ? ORDER BY FECHA_CREACION ASC";
        List<Incidencia> incidencias = new ArrayList<>();
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                pstmt.setString(1, tecnicoDni);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        incidencias.add(buildIncidenciaFromResultSet(rs));
                    }
                }
            } catch (SQLException e) { e.printStackTrace(); throw new RuntimeException(e); }
        } catch (ClassNotFoundException e) { e.printStackTrace(); throw new RuntimeException(e); }
        return incidencias;
    }

    @Override
    public List<Incidencia> findBySolicitanteDni(String solicitanteDni) {
        String SQL = "SELECT * FROM INCIDENCIAS WHERE SOLICITANTE = ? ORDER BY FECHA_CREACION ASC";
        List<Incidencia> incidencias = new ArrayList<>();
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                pstmt.setString(1, solicitanteDni);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        incidencias.add(buildIncidenciaFromResultSet(rs));
                    }
                }
            } catch (SQLException e) { e.printStackTrace(); throw new RuntimeException(e); }
        } catch (ClassNotFoundException e) { e.printStackTrace(); throw new RuntimeException(e); }
        return incidencias;
    }
    

    
    private Incidencia buildIncidenciaFromResultSet(ResultSet rs) throws SQLException {
        Incidencia inc = new Incidencia();
        inc.setId(rs.getInt("ID"));
        inc.setTitulo(rs.getString("TITULO"));
        inc.setDescripcion(rs.getString("DESCRIPCION"));
        inc.setFechaCreacion(rs.getObject("FECHA_CREACION", LocalDateTime.class));
        inc.setCategoria(rs.getString("CATEGORIA"));
        
        
        inc.setSolicitanteDni(rs.getString("SOLICITANTE"));
        inc.setTecnicoDni(rs.getString("TECNICO"));
        
        return inc;
    }



    @Override
    public Map<String, Integer> incidenciasCategoria() {
        HashMap<String,Integer> categorias= new HashMap<>();
    categorias.put("Internet", 0);
    categorias.put("Ordenador", 0);
    categorias.put("Telefonia", 0);
    try {
        Class.forName("org.hsqldb.jdbc.JDBCDriver");
        try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
            Statement stmt = con.createStatement();) {
            ResultSet rs = stmt.executeQuery("SELECT CATEGORIA, COUNT(*) AS total FROM INCIDENCIAS GROUP BY CATEGORIA" );
            
            while (rs.next()) {
                String estado = rs.getString("CATEGORIA");
                int total = rs.getInt("total");
                categorias.put(estado, total);       
            }
            return categorias;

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
    public void update(Incidencia incidencia) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public Incidencia findByIncidencia(HistorialEstado id) {
       Incidencia incidencia = new Incidencia();
        String SQL = "SELECT ID,TITULO,CATEGORIA,FECHA_CREACION FROM INCIDENCIAS WHERE ID = ?";
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL)) {
                pstmt.setInt(1, id.getIncidenciaId());
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        incidencia.setId(rs.getInt("ID"));
                       incidencia.setTitulo(rs.getString("TITULO"));
                       incidencia.setCategoria(rs.getString("CATEGORIA"));
                       incidencia.setFechaCreacion(rs.getObject("FECHA_CREACION", LocalDateTime.class));
                    }
                }
            } catch (SQLException e) { e.printStackTrace(); throw new RuntimeException(e); }
        } catch (ClassNotFoundException e) { e.printStackTrace(); throw new RuntimeException(e); }
        return incidencia; 
    }



    @Override
    public List<Incidencia> findFiltered(String dniEmpleado, String estado) {
        // TODO Auto-generated method stub
        StringBuilder SQL = new StringBuilder("SELECT * FROM INCIDENCIAS I WHERE 1=1");
        
        // Usamos una lista para guardar los parámetros del PreparedStatement
        List<Object> params = new ArrayList<>();
        
        // 1. Añadir filtro de Empleado (si se proporcionó)
        if (dniEmpleado != null && !dniEmpleado.trim().isEmpty()) {
            SQL.append(" AND (I.SOLICITANTE = ? OR I.TECNICO = ?)");
            params.add(dniEmpleado);
            params.add(dniEmpleado);
        }
        
        // 2. Añadir filtro de Estado (si se proporcionó)
        if (estado != null && !estado.trim().isEmpty()) {
            // Esta subconsulta es compleja:
            // Selecciona todas las incidencias (I.ID) donde...
            // el último estado registrado (HE.ESTADO_NUEVO) coincida con el filtro.
            SQL.append(" AND I.ID IN (");
            SQL.append("   SELECT HE.INCIDENCIA FROM HISTORIALESTADOS HE");
            SQL.append("   WHERE HE.FECHA = (SELECT MAX(H2.FECHA) FROM HISTORIALESTADOS H2 WHERE H2.INCIDENCIA = HE.INCIDENCIA)");
            SQL.append("   AND HE.ESTADO_NUEVO = ?");
            SQL.append(")");
            params.add(estado);
        }
        
        SQL.append(" ORDER BY I.FECHA_CREACION DESC");
        
        List<Incidencia> incidencias = new ArrayList<>();
        
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
            try (Connection con = DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/localDB", "sa", "");
                 PreparedStatement pstmt = con.prepareStatement(SQL.toString())) {
                
                // 3. Asignar los parámetros dinámicos al PreparedStatement
                int i = 1;
                for (Object param : params) {
                    pstmt.setObject(i++, param);
                }
                
                // 4. Ejecutar consulta
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        // Reutilizamos tu método helper para construir el objeto
                        incidencias.add(buildIncidenciaFromResultSet(rs));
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
        
        return incidencias;
    }
        
    

   
}