package br.com.academiadosdevs.streamverse.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Conteudo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String titulo;
    private String genero;
    private String urlCapa;
    // Mantém o nome da coluna antiga para não perder os banners já cadastrados.
    @Column(name = "urlbanner")
    private String urlBanner;
    @Enumerated(EnumType.STRING)
    private  TipoConteudo tipo;
    @Column(length = 1000)
    private String descricao;

    @JsonIgnore
    @OneToMany(mappedBy = "conteudo")
    private List<Video> videos = new ArrayList<>();


    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getUrlCapa() {
        return urlCapa;
    }
    public void setUrlCapa(String urlCapa) {
        this.urlCapa = urlCapa;
    }
    public String getUrlBanner() {
        return urlBanner;
    }
    public void setUrlBanner(String urlBanner) {
        this.urlBanner = urlBanner;
    }
    public TipoConteudo getTipo() {
        return tipo;
    }
    public void setTipo(TipoConteudo tipo) {
        this.tipo = tipo;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    
}
