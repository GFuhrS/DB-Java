package entidades;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.*;

import enums.StatusInscricao;

@Entity
@SequenceGenerator(name = "seq_inscricao", sequenceName = "seq_inscricao", allocationSize = 1)
public class Inscricao implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_inscricao")
    private Long idInscricao;

    private LocalDate data;

    @Enumerated(EnumType.STRING)
    private StatusInscricao situacao;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "id_participante")
    private Participante participante;

    @ManyToOne
    @JoinColumn(name = "id_evento")
    private Evento evento;

    public Inscricao() {
    }

    public Inscricao(LocalDate data, StatusInscricao situacao, Participante participante, Evento evento) {
        this.data = data;
        this.situacao = situacao;
        this.participante = participante;
        this.evento = evento;
    }

    public Long getIdInscricao() {
        return idInscricao;
    }

    public void setIdInscricao(Long idInscricao) {
        this.idInscricao = idInscricao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public StatusInscricao getSituacao() {
        return situacao;
    }

    public void setSituacao(StatusInscricao situacao) {
        this.situacao = situacao;
    }

    public Participante getParticipante() {
        return participante;
    }

    public void setParticipante(Participante participante) {
        this.participante = participante;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    @Override
    public String toString() {
        return "Inscricao [idInscricao=" + idInscricao 
                + ", data=" + data 
                + ", situacao=" + situacao 
                + ", participante=" + participante + "]";
    }


}