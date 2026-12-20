package br.com.academiadosdevs.streamverse.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private Integer temporada;
    private Integer numero;
    private String urlYoutube;
    private Integer fimAberturaSegundos;
    private Integer segundosAssistidos = 0;
    @ManyToOne
    @JoinColumn(name = "conteudo_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnoreProperties("videos")
    private Conteudo conteudo;

    public Video() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getTemporada() {
        return temporada;
    }

    public void setTemporada(Integer temporada) {
        this.temporada = temporada;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getUrlYoutube() {
        return urlYoutube;
    }

    public void setUrlYoutube(String urlYoutube) {
        this.urlYoutube = urlYoutube;
    }

    public Integer getFimAberturaSegundos() {
        return fimAberturaSegundos;
    }

    public void setFimAberturaSegundos(Integer fimAberturaSegundos) {
        this.fimAberturaSegundos = fimAberturaSegundos;
    }

    public Integer getSegundosAssistidos() {
        return segundosAssistidos;
    }

    public void setSegundosAssistidos(Integer segundosAssistidos) {
        this.segundosAssistidos = segundosAssistidos;
    }

    public Conteudo getConteudo() {
        return conteudo;
    }

    public void setConteudo(Conteudo conteudo) {
        this.conteudo = conteudo;
    }
    
}
