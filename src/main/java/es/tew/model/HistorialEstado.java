package es.tew.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class HistorialEstado implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int incidenciaId;
    private LocalDateTime fecha;
    private String estadoAnterior;
    private String estadoNuevo;
    public HistorialEstado(int int1, LocalDateTime timestamp) {
    id=int1;
    fecha=timestamp;}
    public HistorialEstado() {
    }
    public static long getSerialversionuid() {
        return serialVersionUID;
    }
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
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    public String getEstadoAnterior() {
        return estadoAnterior;
    }
    public void setEstadoAnterior(String estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }
    public String getEstadoNuevo() {
        return estadoNuevo;
    }
    public void setEstadoNuevo(String estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

}
