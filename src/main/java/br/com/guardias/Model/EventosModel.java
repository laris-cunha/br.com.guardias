package br.com.guardias.Model;

import jakarta.persistence.*;

// Tabela eventos

@Entity
@Table(name = "eventos")
public class EventosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String cidade;

    @Column(nullable = false)
    private String data_evento;

    @Column(nullable = true)
    private String link_post;

    public EventosModel() {}

    public EventosModel(Long id, String titulo, String cidade, String data_evento, String link_post) {
        this.id = id;
        this.titulo = titulo;
        this.cidade = cidade;
        this.data_evento = data_evento;
        this.link_post = link_post;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getData_evento() { return data_evento; }
    public void setData_evento(String data_evento) { this.data_evento = data_evento; }

    public String getLink_post() { return link_post; }
    public void setLink_post(String link_post) { this.link_post = link_post; }

}