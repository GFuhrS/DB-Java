package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import enums.StatusEvento;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@SequenceGenerator(name = "seq_evento", sequenceName = "seq_evento", allocationSize = 1)
public abstract class Evento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_evento")
    private Long idEvento;

    private String nome;

    private LocalDate duracao;

    @Enumerated(EnumType.STRING)
    private StatusEvento situacao;

    private String descricao;

    private int capacidadeMaxima;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_cronograma")
    private Cronograma cronograma;

    @OneToMany(mappedBy = "evento", cascade = CascadeType.ALL)
    private List<Inscricao> inscricoes = new ArrayList<>();

    public Evento() {
    }

    public Evento(String nome, LocalDate duracao, StatusEvento situacao, String descricao, int capacidadeMaxima) {
        this.nome = nome;
        this.duracao = duracao;
        this.situacao = situacao;
        this.descricao = descricao;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public Long getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(Long idEvento) {
        this.idEvento = idEvento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public LocalDate getDuracao() {
        return duracao;
    }

    public void setDuracao(LocalDate duracao) {
        this.duracao = duracao;
    }

    public StatusEvento getSituacao() {
        return situacao;
    }

    public void setSituacao(StatusEvento situacao) {
        this.situacao = situacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public Cronograma getCronograma() {
        return cronograma;
    }

    public void setCronograma(Cronograma cronograma) {
        this.cronograma = cronograma;
    }

    public List<Inscricao> getInscricoes() {
        return inscricoes;
    }

    public void setInscricoes(List<Inscricao> inscricoes) {
        this.inscricoes = inscricoes;
    }

    @Override
    public String toString() {
        return "Evento [idEvento=" + idEvento 
                + ", nome=" + nome 
                + ", duracao=" + duracao 
                + ", situacao=" + situacao 
                + ", descricao=" + descricao 
                + ", capacidadeMaxima=" + capacidadeMaxima + "]";
    }

}