package com.iplacex.discografia.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "albums")
public class Disco {
    @Id
    private String id;
    private String titulo;
    private String artista;
    private Integer anio;
    private String genero;

    public Disco() {}

    public Disco(String id, String titulo, String artista, Integer anio, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.anio = anio;
        this.genero = genero;
    }

    // Getters/Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}
