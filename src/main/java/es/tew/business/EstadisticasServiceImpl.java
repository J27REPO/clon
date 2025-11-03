package es.tew.business;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.time.Duration;
import java.time.LocalDateTime;

import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;
import es.tew.persistence.HistorialEstadoDAO;
import es.tew.persistence.IncidenciaDAO;

public class EstadisticasServiceImpl implements EstadisticasService {
private final HistorialEstadoDAO historialEstadoDAO = PersistenceFactory.getHistorialEstadosDAO();
    private final IncidenciaDAO incidenciaDAO = PersistenceFactory.getIncidenciaDAO();
    @Override
    public HashMap<String, Integer> contIncidenciasPorEstado() throws Exception {
        try {
            return PersistenceFactory.getHistorialEstadosDAO().contarIncidenciasEstado();
        } catch (Exception e) {
            throw new Exception("Error al contar incidencias por estado: " + e.getMessage());
        }
    }

    @Override
    public Map<String, Integer> contIncidenciasPorCategoria() throws Exception {
        try {
            return PersistenceFactory.getIncidenciaDAO().incidenciasCategoria();
        } catch (Exception e) {
            throw new Exception("Error al contar incidencias por categoría: " + e.getMessage());
        }
    }

    @Override
    public String tiempoMedioResolucion() throws Exception {
        try {
            List<HistorialEstado> h = PersistenceFactory.getHistorialEstadosDAO().HistorialEstadoCerrada(); // Fechas de cierre
            List<HistorialEstado> a = PersistenceFactory.getHistorialEstadosDAO().HistorialEstadoAbierta_C(h); // Fechas de apertura correspondientes

            if (h == null || a == null || h.isEmpty() || a.isEmpty()) {
                return "No hay incidencias para calcular";
            }

            long totalSegundos = 0;
            int contador = 0;

            Iterator<HistorialEstado> itH = h.iterator();
            Iterator<HistorialEstado> itA = a.iterator();

            while (itH.hasNext() && itA.hasNext()) {
                LocalDateTime cierre = itH.next().getFecha();
                LocalDateTime apertura = itA.next().getFecha();

                if (cierre != null && apertura != null) {
                    long diferencia = java.time.Duration.between(apertura, cierre).getSeconds();
                    totalSegundos += diferencia;
                    contador++;
                }
            }

            if (contador == 0) {
                return "No hay incidencias para calcular";
            }

            long promedioSegundos = totalSegundos / contador;
            Duration duracionPromedio = Duration.ofSeconds(promedioSegundos);

            long dias = duracionPromedio.toDays();
            long horas = duracionPromedio.toHours() % 24;
            long minutos = duracionPromedio.toMinutes() % 60;
            long segundos = duracionPromedio.getSeconds() % 60;

            String tiempoMedioStr = dias + " días " + horas + " horas " + minutos + " minutos " + segundos + " segundos";

            return tiempoMedioStr;
        } catch (Exception e) {
            throw new Exception("Error al calcular el tiempo medio: " + e.getMessage());
        }
    }

    @Override
    public Incidencia historialMasAntiguo() {
        HistorialEstado historialMasAntiguo = historialEstadoDAO.IncidenciaMasAntigua();
        
        if (historialMasAntiguo == null || historialMasAntiguo.getIncidenciaId() == 0) {
            return null; 
        }
        
        return incidenciaDAO.findByIncidencia(historialMasAntiguo); 
    }
    @Override
    public String findLatestEstado(int incidenciaId) {
        return historialEstadoDAO.findLatestEstadoByIncidenciaId((long) incidenciaId);
    }
    
   
    @Override
    public Incidencia incidenciaPorHistorial(HistorialEstado historial) throws Exception {
        if (historial == null) {
            return null;
        }
        try {
            return PersistenceFactory.getIncidenciaDAO().findByIncidencia(historial);
        } catch (Exception e) {
            throw new Exception("Error al obtener la incidencia: " + e.getMessage());
        }
    }
    
    
}
