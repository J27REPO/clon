package es.tew.presentation;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

import es.tew.business.EstadisticasService;
import es.tew.business.HistorialEstadoService;
import es.tew.business.IncidenciaService;
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;
import es.tew.model.Usuario;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("BeanIncidencias")
@jakarta.faces.view.ViewScoped
public class BeanIncidencias implements Serializable {
    
    // Asumo que tu interfaz de servicio y la factoría están correctas
    private final HistorialEstadoService historialService = ServiceFactory.getHistorialEstadoService();
    
    private static final long serialVersionUID = 1L;
    private IncidenciaService incidenciaService;
    private Incidencia nuevaIncidencia;    
    private List<Incidencia> listaIncidencias;

    

    @PostConstruct
    public void init() {
        
        this.incidenciaService = ServiceFactory.getIncidenciaService();
        this.nuevaIncidencia = new Incidencia();
        this.listaIncidencias = new ArrayList<>();        
        Usuario usuarioLogueado = getSessionUser();
        
        if (usuarioLogueado != null) {
            try {
                this.listaIncidencias = incidenciaService.listarIncidenciasPorUsuario(usuarioLogueado);
            } catch (Exception e) {
                FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo cargar la lista de incidencias."));
                e.printStackTrace();
            }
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
        
        return null; // Devuelve null si no hay historial o hay un error
    }

    public String guardarIncidencia() {
        try {
            Usuario solicitante = getSessionUser();
            if (solicitante == null) {
                FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de Sesión", "Su sesión ha expirado. Por favor, inicie sesión de nuevo."));
                return null;  
            }

            
            incidenciaService.crearNuevaIncidencia(nuevaIncidencia, solicitante);
            
            FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_INFO, "ÉxitoCreacion", "Incidencia creada correctamente."));
                
            return "exitoCreacion";

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al crear", e.getMessage()));
            e.printStackTrace();
            return null; 
        }
    }
    

    private Usuario getSessionUser() {
        Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
        return (Usuario) session.get("LOGGEDIN_USER");
    }

    // --- Getters y Setters ---

    public Incidencia getNuevaIncidencia() {
        return nuevaIncidencia;
    }

    public void setNuevaIncidencia(Incidencia nuevaIncidencia) {
        this.nuevaIncidencia = nuevaIncidencia;
    }

    public List<Incidencia> getListaIncidencias() {
        return listaIncidencias;
    }

    public void setListaIncidencias(List<Incidencia> listaIncidencias) {
        this.listaIncidencias = listaIncidencias;
    }
}