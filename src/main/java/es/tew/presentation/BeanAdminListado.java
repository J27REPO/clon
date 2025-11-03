package es.tew.presentation;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays; 

import es.tew.business.IncidenciaService;
import es.tew.business.UsuarioService;
import es.tew.business.HistorialEstadoService; 
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;
import es.tew.model.Usuario;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("BeanAdminListado") 
@jakarta.faces.view.ViewScoped 
public class BeanAdminListado implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private IncidenciaService incidenciaService;
    private UsuarioService usuarioService;
    private HistorialEstadoService historialService; 
    
    private List<Incidencia> listaIncidencias;
    private List<Usuario> listaEmpleados;
    private List<String> listaEstados;
    private String filtroEmpleadoDni;
    private String filtroEstado;
    
    @PostConstruct
    public void init() {
        this.incidenciaService = ServiceFactory.getIncidenciaService();
        this.usuarioService = ServiceFactory.getUsuarioService();
        this.historialService = ServiceFactory.getHistorialEstadoService(); 
        
        try {
            this.listaIncidencias = incidenciaService.findAll(); 
            this.listaEmpleados = usuarioService.findAll();
            this.listaEstados = Arrays.asList("Abierta", "En Proceso", "Cerrada", "Pendiente"); 
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo cargar la página."));
            e.printStackTrace();
        }
    }

    
    public void aplicarFiltros() {
        try {
            this.listaIncidencias = incidenciaService.findFiltered(filtroEmpleadoDni, filtroEstado);
        } catch (Exception e) {
             e.printStackTrace();
        }
    }
    

    public LocalDateTime obtenerHistorialPorIncidencia(int incidenciaId) {
        try {
            HistorialEstado hist = historialService.findLatestEstadoByIncidenciaIdInt(incidenciaId);
            
            if (hist != null) {
                return hist.getFecha();
            }
        
        } catch (Exception e) {
            System.err.println("Error obteniendo historial para ID " + incidenciaId + ": " + e.getMessage());
        }
        
        return null; 
    }

    public List<Incidencia> getListaIncidencias() {
        return listaIncidencias;
    }
    public void setListaIncidencias(List<Incidencia> listaIncidencias) {
        this.listaIncidencias = listaIncidencias;
    }
    public List<Usuario> getListaEmpleados() {
        return listaEmpleados;
    }
    public void setListaEmpleados(List<Usuario> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }
    public List<String> getListaEstados() {
        return listaEstados;
    }
    public void setListaEstados(List<String> listaEstados) {
        this.listaEstados = listaEstados;
    }
    public String getFiltroEmpleadoDni() {
        return filtroEmpleadoDni;
    }
    public void setFiltroEmpleadoDni(String filtroEmpleadoDni) {
        this.filtroEmpleadoDni = filtroEmpleadoDni;
    }
    public String getFiltroEstado() {
        return filtroEstado;
    }
    public void setFiltroEstado(String filtroEstado) {
        this.filtroEstado = filtroEstado;
    }
}