package es.tew.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Comentario implements Serializable {
    private int id;
    private int incidenciaId;
    private String autor;
    private LocalDateTime fecha;
    private String mensaje;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getIncidenciaId() {
        return incidenciaId;
    }
    public void setIncidenciaId(int incidenciaId) {
        this.incidenciaId = incidenciaId;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    public String getMensaje() {
        return mensaje;
    }
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    
   
}
