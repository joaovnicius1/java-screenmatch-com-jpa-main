package br.com.joao.screenmatch.model;

import br.com.joao.screenmatch.service.traducao.ConsultaMyMemory;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "series")
public class Serie {

    public Long getId() {
        return id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    private Integer totalTemporadas;
    private double avaliacao;

    @Enumerated(EnumType.STRING)
    private Categoria genero;

    private String atores;
    private String poster;
    private String sinopse;

    @OneToMany(mappedBy = "serie", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Episodio> episodios = new ArrayList<>();

    public List<Episodio> getEpisodios() {
        return episodios;
    }

    public void setEpisodios(List<Episodio> episodios) {
        this.episodios.clear();
        for (Episodio episodio : episodios) {
            episodio.setSerie(this);
            this.episodios.add(episodio);
        }
    }

    public Serie() {}

    public Serie(DadosSerie dadosSerie){
        this.titulo = dadosSerie.titulo();
        this.totalTemporadas = dadosSerie.totalTemporadas();

        String avaliacaoStr = dadosSerie.avaliacao();
        if (avaliacaoStr == null || avaliacaoStr.equals("N/A")) {
            this.avaliacao = 0.0;
        } else {
            try {
                this.avaliacao = Double.valueOf(avaliacaoStr);
            } catch (NumberFormatException e) {
                this.avaliacao = 0.0;
            }
        }

        if (dadosSerie.genero() != null && !dadosSerie.genero().isEmpty()) {
            this.genero = Categoria.fromString(
                    dadosSerie.genero().split(",")[0].trim()
            );
        } else {
            this.genero = null;
        }

        this.atores = dadosSerie.atores() != null ? dadosSerie.atores() : "";
        this.poster = dadosSerie.poster() != null ? dadosSerie.poster() : "";
        this.sinopse = ConsultaMyMemory.obterTraducao(dadosSerie.sinopse()).trim();
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getTotalTemporadas() {
        return totalTemporadas;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public Categoria getGenero() {
        return genero;
    }

    public String getAtores() {
        return atores;
    }

    public String getPoster() {
        return poster;
    }

    public String getSinopse() {
        return sinopse;
    }

    @Override
    public String toString() {
        return "genero=" + genero +
                ", titulo='" + titulo + '\'' +
                ", totalTemporadas=" + totalTemporadas +
                ", avaliacao=" + avaliacao +
                ", atores='" + atores + '\'' +
                ", poster='" + poster + '\'' +
                ", sinopse='" + sinopse + '\'' +
                ", episodios='" + episodios + '\'';
    }
}