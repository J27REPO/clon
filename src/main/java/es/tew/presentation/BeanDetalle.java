package es.tew.presentation;

import java.io.Serializable;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import es.tew.business.ComentarioService; 
import es.tew.business.HistorialEstadoService; 
import es.tew.business.IncidenciaService;
import es.tew.infraestructure.ServiceFactory;
import es.tew.model.Comentario; 
import es.tew.model.HistorialEstado;
import es.tew.model.Incidencia;
import es.tew.model.Usuario;
import jakarta.ejb.Local;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named("BeanDetalle") 
@ViewScoped
public class BeanDetalle implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idIncidencia;
    private Incidencia incidencia;
    private String estadoOriginal; 

    private List<Comentario> comentarios;
    private List<HistorialEstado> historial;
    
    private Comentario nuevoComentario;

    private List<String> estadosDisponibles;
    
    private IncidenciaService incidenciaService;
    private ComentarioService comentarioService;
    private HistorialEstadoService historialEstadoService;

    public BeanDetalle() {
        incidenciaService = ServiceFactory.getIncidenciaService();
        comentarioService = ServiceFactory.getComentarioService();
        historialEstadoService = ServiceFactory.getHistorialEstadoService();

        incidencia = new Incidencia(); 
        nuevoComentario = new Comentario();
        comentarios = new ArrayList<>();
        historial = new ArrayList<>();
    }

    public void cargarIncidencia() {
        if (idIncidencia == null) {
            addErrorMessage("Error", "No se ha proporcionado un ID de incidencia.");
            return;
        }

        try {
            Optional<Incidencia> optInc = incidenciaService.findById(idIncidencia);
            
            if (optInc.isEmpty()) {
                addErrorMessage("Error", "No se encontró la incidencia con ID: " + idIncidencia);
                return;
            }
            this.incidencia = optInc.get();
            this.estadoOriginal = this.incidencia.getEstado(); 

            this.comentarios = comentarioService.findByIncidenciaId(idIncidencia);
            this.historial = historialEstadoService.findByIncidenciaId(idIncidencia);
            
            if (isTecnico()) { 
                this.estadosDisponibles = List.of("En progreso", "Pendiente de usuario", "Cerrada");
            }

        } catch (Exception e) {
            addErrorMessage("Error al cargar", "Se produjo un error al cargar los datos de la incidencia.");
            e.printStackTrace();
        }
    }
    
    public void addComentario() {
        try {
            if (isIncidenciaCerrada()) {
                addErrorMessage("Acción bloqueada", "No se puede añadir un comentario a una incidencia cerrada.");
                return;
            }

            Usuario autor = getSessionUser();
            if (autor == null) {
                addErrorMessage("Error", "Tu sesión ha caducado. Vuelve a iniciar sesión.");
                return;
            }
            
            nuevoComentario.setAutor(autor);
            nuevoComentario.setFecha(LocalDateTime.now());
            nuevoComentario.setIncidenciaId(incidencia.getId());
            
            comentarioService.save(nuevoComentario);
            
            this.comentarios = comentarioService.findByIncidenciaId(idIncidencia);
            this.nuevoComentario = new Comentario();
            
            addInfoMessage("Éxito", "Comentario añadido.");
            
        } catch (Exception e) {
            addErrorMessage("Error", "No se pudo añadir el comentario.");
            e.printStackTrace();
        }
    }
    
 
    public void guardarCambios() {
        try {
            if ("Cerrada".equals(this.estadoOriginal)) {
                addErrorMessage("Acción bloqueada", "No se pueden guardar cambios en una incidencia cerrada.");
                return;
            }
            
            if (!this.estadoOriginal.equals(this.incidencia.getEstado())) {
                
                HistorialEstado nuevoHistorial = new HistorialEstado();
                nuevoHistorial.setIncidenciaId(this.incidencia.getId());
                nuevoHistorial.setFecha(LocalDateTime.now());
                nuevoHistorial.setEstadoAnterior(this.estadoOriginal);
                nuevoHistorial.setEstadoNuevo(this.incidencia.getEstado());
                
                historialEstadoService.save(nuevoHistorial); 
                
                addInfoMessage("Estado Actualizado", "El estado ha cambiado a: " + this.incidencia.getEstado());
            } else {
                // Si no cambió, no hacemos nada
                addInfoMessage("Sin cambios", "No se detectaron cambios en el estado.");
            }
            

            cargarIncidencia();  

        } catch (Exception e) {
            addErrorMessage("Error", "No se pudieron guardar los cambios.");
            e.printStackTrace();
        }
    }
    

    public boolean isIncidenciaCerrada() {
        return "Cerrada".equals(this.incidencia.getEstado());
    }

    private Usuario getSessionUser() {
        Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
        return (Usuario) session.get("LOGGEDIN_USER");
    }
    
    private boolean isTecnico() {
         Usuario u = getSessionUser();
         return u != null && "Tecnico".equals(u.getRol());
    }
    
    
    private void addErrorMessage(String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_ERROR, summary, detail));
    }
    
    private void addInfoMessage(String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail));
    }


    public Long getIdIncidencia() { return idIncidencia; }
    public void setIdIncidencia(Long idIncidencia) { this.idIncidencia = idIncidencia; }
    public Incidencia getIncidencia() { return incidencia; }
    public void setIncidencia(Incidencia incidencia) { this.incidencia = incidencia; }
    public List<Comentario> getComentarios() { return comentarios; }
    public void setComentarios(List<Comentario> comentarios) { this.comentarios = comentarios; }
    public List<HistorialEstado> getHistorial() { return historial; }
    public void setHistorial(List<HistorialEstado> historial) { this.historial = historial; }
    public Comentario getNuevoComentario() { return nuevoComentario; }
    public void setNuevoComentario(Comentario nuevoComentario) { this.nuevoComentario = nuevoComentario; }
    
    
    public List<String> getEstadosDisponibles() { return estadosDisponibles; }
    public void setEstadosDisponibles(List<String> estadosDisponibles) { this.estadosDisponibles = estadosDisponibles; }
}