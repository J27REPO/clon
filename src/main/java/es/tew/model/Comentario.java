package es.tew.model;

import java.io.Serializable;
import java.sql.Timestamp;

public class Comentario implements Serializable {
    private Long id;
    private String texto;
    private Timestamp fecha;
    private Usuario autor;
    private Incidencia incidencia;
    public Comentario(){
        this.fecha = new Timestamp(System.currentTimeMillis());
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }
    public Incidencia getIncidencia() {
        return incidencia;
    }

    public void setIncidencia(Incidencia incidencia) {
        this.incidencia = incidencia;
    }
    public Timestamp getFecha() {
        return fecha;
    }
    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }


}
