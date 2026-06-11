package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import enums.TipoParticipante;

@Entity
@SequenceGenerator(name = "seq_participante", sequenceName = "seq_participante", allocationSize = 1)
public class Participante implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_participante")
    private Long idParticipante;

    private String nome;

    @ElementCollection
    @CollectionTable(
        name = "participante_email",
        joinColumns = @JoinColumn(name = "id_participante")
    )
    @Column(name = "email")
    private List<String> email = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private TipoParticipante tipo;

    private LocalDate dataCadastro;

    public Participante() {
    }

    public Participante(String nome, TipoParticipante tipo, LocalDate dataCadastro) {
        this.nome = nome;
        this.tipo = tipo;
        this.dataCadastro = dataCadastro;
    }

    public Long getIdParticipante() {
        return idParticipante;
    }

    public void setIdParticipante(Long idParticipante) {
        this.idParticipante = idParticipante;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public List<String> getEmail() {
        return email;
    }

    public void setEmail(List<String> email) {
        this.email = email;
    }

    public TipoParticipante getTipo() {
        return tipo;
    }

    public void setTipo(TipoParticipante tipo) {
        this.tipo = tipo;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    @Override
    public String toString() {
        return "Participante [idParticipante=" + idParticipante 
                + ", nome=" + nome 
                + ", email=" + email 
                + ", tipo=" + tipo 
                + ", dataCadastro=" + dataCadastro + "]";
    }
}