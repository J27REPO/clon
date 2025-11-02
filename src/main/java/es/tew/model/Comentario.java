package es.tew.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Comentario implements Serializable {
    
    private int id;
    private int incidenciaId;
    private LocalDateTime fecha;
    private String mensaje; 

    private Usuario autor;
    
    private String autorDni;

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIncidenciaId() { return incidenciaId; }
    public void setIncidenciaId(int incidenciaId) { this.incidenciaId = incidenciaId; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    
    public String getTexto() { return mensaje; }
    public void setTexto(String mensaje) { this.mensaje = mensaje; }
    
    public Usuario getAutor() { return autor; }
    public void setAutor(Usuario autor) { this.autor = autor; }
    public String getAutorDni() { return autorDni; }
    public void setAutorDni(String autorDni) { this.autorDni = autorDni; }
}