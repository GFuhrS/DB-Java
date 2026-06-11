package entidades;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.*;

import enums.StatusAtividade;

@Entity
@SequenceGenerator(name = "seq_atividade", sequenceName = "seq_atividade", allocationSize = 1)
public class Atividade implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_atividade")
    private Long idAtividade;

    private String nome;

    private LocalDateTime dataHoraInicio;

    private LocalDateTime dataHoraFim;

    @Enumerated(EnumType.STRING)
    private StatusAtividade situacao;

    private String responsavel;

    public Atividade() {
    }

    public Atividade(String nome, LocalDateTime dataHoraInicio, LocalDateTime dataHoraFim,
                     StatusAtividade situacao, String responsavel) {
        this.nome = nome;
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraFim = dataHoraFim;
        this.situacao = situacao;
        this.responsavel = responsavel;
    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public LocalDateTime getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(LocalDateTime dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }

    public StatusAtividade getSituacao() {
        return situacao;
    }

    public void setSituacao(StatusAtividade situacao) {
        this.situacao = situacao;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    @Override
    public String toString() {
        return "Atividade [idAtividade=" + idAtividade 
                + ", nome=" + nome 
                + ", dataHoraInicio=" + dataHoraInicio 
                + ", dataHoraFim=" + dataHoraFim 
                + ", situacao=" + situacao 
                + ", responsavel=" + responsavel + "]";
    }
}