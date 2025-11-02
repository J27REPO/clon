package es.tew.business;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import es.tew.infraestructure.PersistenceFactory;
import es.tew.model.HistorialEstado;

public class EstadisticasServiceImpl implements EstadisticasService {

    @Override
    public HashMap<String, Integer> contIncidenciasPorEstado() {
        return PersistenceFactory.getHistorialEstadosDAO().contarIncidenciasEstado();
    }

    @Override
    public Map<String, Integer> contIncidenciasPorCategoria() {
        return PersistenceFactory.getIncidenciaDAO().incidenciasCategoria();
    }

    @Override
    public Timestamp tiempoMedioResolucion() {
        List<HistorialEstado> h = PersistenceFactory.getHistorialEstadosDAO().HistorialEstadoCerrada();   // Fechas de cierre
        List<HistorialEstado> a = PersistenceFactory.getHistorialEstadosDAO().HistorialEstadoAbierta_C(h); // Fechas de apertura correspondientes
    
        long totalTiempo = 0;
        int contador = 0;
    
        Iterator<HistorialEstado> itH = h.iterator();
        Iterator<HistorialEstado> itA = a.iterator();
    
        while (itH.hasNext() && itA.hasNext()) {
            LocalDateTime timeh = itH.next().getFecha(); // Fecha de cierre
            LocalDateTime timea = itA.next().getFecha(); // Fecha de apertura
    
            if (timeh != null && timea != null) {
                long diferencia = java.sql.Timestamp.valueOf(timeh).getTime() - java.sql.Timestamp.valueOf(timea).getTime();
                totalTiempo += diferencia;
                contador++;
            }
        }
    
        if (contador == 0) {
            return null; // No hay incidencias cerradas
        }
    
        long mediaMilis = totalTiempo / contador;
        return new Timestamp(mediaMilis);
    }
    
    
}
