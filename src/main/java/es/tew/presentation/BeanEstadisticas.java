package es.tew.presentation;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import es.tew.business.EstadisticasService;
import es.tew.business.UsuarioService;
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.Usuario;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.view.ViewScoped;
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
 private Timestamp tiempoMedio;

    @PostConstruct
    public void init() {
    estadisticasCategorias=estadisticasService.contIncidenciasPorCategoria();
    estadisticasEstados=estadisticasService.contIncidenciasPorEstado();
    numAbiertas=estadisticasEstados.get("Abierta");
    numAbiertas=estadisticasEstados.get("En Progreso");
    numAbiertas=estadisticasEstados.get("Pendiente de usuario");
    numAbiertas=estadisticasEstados.get("Cerrada");
    numInternet=estadisticasCategorias.get("Internet");
    numTelefonia=estadisticasCategorias.get("Telefonia");
    numOrdenador=estadisticasCategorias.get("Ordenador");
    tiempoMedio=estadisticasService.tiempoMedioResolucion();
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

    public Timestamp getTiempoMedio() {
        return tiempoMedio;
    }

    public void setTiempoMedio(Timestamp tiempoMedio) {
        this.tiempoMedio = tiempoMedio;
    }





}
