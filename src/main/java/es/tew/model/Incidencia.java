package es.tew.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDateTime;


public class Incidencia implements Serializable {
    private int id;
    private String titulo;
    private String descripcion;
    private LocalDateTime fechaCreacion;
    private String categoria;
    private Usuario solicitante;
    private Usuario tecnico;
    private String estado;
    private String solicitanteDni;
    private String tecnicoDni;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public Usuario getSolicitante() {
        return solicitante;
    }
    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }
    public Usuario getTecnico() {
        return tecnico;
    }
    public void setTecnico(Usuario tecnico) {
        this.tecnico = tecnico;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void setSolicitanteDni(String string) {
        solicitanteDni = string;
    }
    public void setTecnicoDni(String string) {
        tecnicoDni = string;
    }
    public String getSolicitanteDni() {
        return solicitanteDni;
    }
    public String getTecnicoDni() {
        return tecnicoDni;
    }

   
    
}
