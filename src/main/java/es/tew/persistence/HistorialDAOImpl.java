package es.tew.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import es.tew.model.HistorialEstado;


public class HistorialDAOImpl implements HistorialDAO {


    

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
                ResultSet rs = stmt.executeQuery("SELECT ID,FECHA FROM HISTORIALESTADO where Estado_Nuevo='Cerrado' ");
                List<HistorialEstado> Historial = new ArrayList<>();
                
                while (rs.next()) {
                    Historial.add(new HistorialEstado(rs.getInt("ID"), rs.getTimestamp("FECHA")) );           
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
                     "SELECT ID,FECHA FROM HISTORIALESTADO where Estado_Nuevo='Abierta' AND ID=?")) {

                pstmt.setInt(1, iterator.next().getId());
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {  // Hay que mover rs.next() para leer datos
                    Historial.add(new HistorialEstado(rs.getInt("ID"), rs.getTimestamp("FECHA")));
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
