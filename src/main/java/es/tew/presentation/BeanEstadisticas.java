package es.tew.presentation;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import es.tew.business.EstadisticasService;
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;


@Named("BeanEstadisticas")
@RequestScoped
public class BeanEstadisticas implements Serializable{

 private final EstadisticasService estadisticasService = ServiceFactory.getEstadisticasService();
 HashMap<String,Integer> estadisticasEstados;
 Map<String,Integer> estadisticasCategorias;
 private int numAbiertas;
 private int numProgreso;
 private int numPendiente;
 private int numCerradas;
 private int numInternet;
 private int numTelefonia;
 private int numOrdenador;
 private String tiempoMedio;
 private Incidencia incidenciaMasAntigua;
 private HistorialEstado historialMasAntiguo;
 private List<Incidencia>incidencias;
 private List<HistorialEstado>historiales;
    @PostConstruct
    public void init() {
        try{
    estadisticasCategorias=estadisticasService.contIncidenciasPorCategoria();
    estadisticasEstados=estadisticasService.contIncidenciasPorEstado();

    numAbiertas   = estadisticasEstados.get("Abierta");
    numProgreso   = estadisticasEstados.get("En progreso");
    numPendiente  = estadisticasEstados.get("Pendiente de usuario");
    numCerradas   = estadisticasEstados.get("Cerrada");    
    numInternet   = estadisticasCategorias.get("Internet");
    numTelefonia  = estadisticasCategorias.get("Telefonia");
    numOrdenador  = estadisticasCategorias.get("Ordenador");    
    tiempoMedio=estadisticasService.tiempoMedioResolucion();
    try {
        historialMasAntiguo = estadisticasService.historialMasAntiguo();
        incidenciaMasAntigua = estadisticasService.incidenciaPorHistorial(historialMasAntiguo);
        System.out.println("Titulo"+ getIncidenciaMasAntigua().getTitulo());
        System.out.println("creación: " +getIncidenciaMasAntigua().getFechaCreacion());
        System.out.println("Ultima"+ getHistorialMasAntiguo().getFecha());
        System.out.println("Estado"+ getHistorialMasAntiguo().getEstadoNuevo());
        System.out.println("Categoría"+ getIncidenciaMasAntigua().getCategoria());
    } catch (NullPointerException npe) {
        incidenciaMasAntigua = null;
        System.err.println("No se pudo calcular la incidencia más antigua: " + npe.getMessage());
    }

} catch (Exception e) {
    e.printStackTrace();
}
        }
        public String redireccion() {
            return "detalle.xhtml?id=" + incidenciaMasAntigua.getId() + "&faces-redirect=true";
        }
        

    public EstadisticasService getEstadisticasService() {
        return estadisticasService;
    }

    public HashMap<String, Integer> getEstadisticasEstados() {
        return estadisticasEstados;
    }

    public void setEstadisticasEstados(HashMap<String, Integer> estadisticasEstados) {
        this.estadisticasEstados = estadisticasEstados;
    }

    public Map<String, Integer> getEstadisticasCategorias() {
        return estadisticasCategorias;
    }

    public void setEstadisticasCategorias(Map<String, Integer> estadisticasCategorias) {
        this.estadisticasCategorias = estadisticasCategorias;
    }

    public int getNumAbiertas() {
        return numAbiertas;
    }

    public void setNumAbiertas(int numAbiertas) {
        this.numAbiertas = numAbiertas;
    }

    public int getNumProgreso() {
        return numProgreso;
    }

    public void setNumProgreso(int numProgreso) {
        this.numProgreso = numProgreso;
    }

    public int getNumPendiente() {
        return numPendiente;
    }

    public void setNumPendiente(int numPendiente) {
        this.numPendiente = numPendiente;
    }

    public int getNumCerradas() {
        return numCerradas;
    }

    public void setNumCerradas(int numCerradas) {
        this.numCerradas = numCerradas;
    }

    public int getNumInternet() {
        return numInternet;
    }

    public void setNumInternet(int numInternet) {
        this.numInternet = numInternet;
    }

    public int getNumTelefonia() {
        return numTelefonia;
    }

    public void setNumTelefonia(int numTelefonia) {
        this.numTelefonia = numTelefonia;
    }

    public int getNumOrdenador() {
        return numOrdenador;
    }

    public void setNumOrdenador(int numOrdenador) {
        this.numOrdenador = numOrdenador;
    }

    public String getTiempoMedio() {
        return tiempoMedio;
    }

    public void setTiempoMedio(String tiempoMedio) {
        this.tiempoMedio = tiempoMedio;
    }

    public Incidencia getIncidenciaMasAntigua() {
        return incidenciaMasAntigua;
    }

    public void setIncidenciaMasAntigua(Incidencia incidenciaMasAntigua) {
        this.incidenciaMasAntigua = incidenciaMasAntigua;
    }
    public HistorialEstado getHistorialMasAntiguo() {
        return historialMasAntiguo;
    }
    public void setHistorialMasAntiguo(HistorialEstado historialMasAntiguo) {
        this.historialMasAntiguo = historialMasAntiguo;
    }





}
