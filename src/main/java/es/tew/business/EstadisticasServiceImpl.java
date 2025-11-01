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
    public String tiempoMedioResolucion() {
        List<HistorialEstado> h = PersistenceFactory.getHistorialEstadosDAO().HistorialEstadoCerrada();   // Fechas de cierre
        List<HistorialEstado> a = PersistenceFactory.getHistorialEstadosDAO().HistorialEstadoAbierta_C(h); // Fechas de apertura correspondientes
    
        if (h == null || a == null || h.isEmpty() || a.isEmpty()) {
            System.out.println("Listas de historial nulas o vacías.");
            return "No hay incidencias para calcular";
        }
    
        long totalSegundos = 0;
        int contador = 0;
    
        Iterator<HistorialEstado> itH = h.iterator();
        Iterator<HistorialEstado> itA = a.iterator();
    
        while (itH.hasNext() && itA.hasNext()) {
            LocalDateTime cierre = itH.next().getFecha();
            LocalDateTime apertura = itA.next().getFecha();
    
            System.out.println("Apertura: " + apertura + ", Cierre: " + cierre);
    
            if (cierre != null && apertura != null) {
                long diferencia = java.time.Duration.between(apertura, cierre).getSeconds();
                System.out.println("Diferencia en segundos: " + diferencia);
                totalSegundos += diferencia;
                contador++;
            }
        }
    
        if (contador == 0) {
            System.out.println("No hay incidencias para calcular.");
            return "No hay incidencias para calcular";
        }
    
        long promedioSegundos = totalSegundos / contador;
        Duration duracionPromedio = Duration.ofSeconds(promedioSegundos);
    
        long dias = duracionPromedio.toDays();
        long horas = duracionPromedio.toHours() % 24;
        long minutos = duracionPromedio.toMinutes() % 60;
        long segundos = duracionPromedio.getSeconds() % 60;
    
        String tiempoMedioStr = dias + " días " + horas + " horas " + minutos + " minutos " + segundos + " segundos";
        System.out.println("Tiempo medio calculado: " + tiempoMedioStr);
    
        return tiempoMedioStr;
    }

    @Override
    public Incidencia IncidenciaMasAntigua() {
        HistorialEstado HistorialEstado = PersistenceFactory.getHistorialEstadosDAO().IncidenciaMasAntigua();
        return PersistenceFactory.getIncidenciaDAO().findByIncidencia(HistorialEstado);

    }
    
    
}
