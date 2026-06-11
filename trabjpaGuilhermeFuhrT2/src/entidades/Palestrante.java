package entidades;

import java.io.Serializable;

import javax.persistence.*;

@Entity
@SequenceGenerator(name = "seq_palestrante", sequenceName = "seq_palestrante", allocationSize = 1)
public class Palestrante implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_palestrante")
    private Long idPalestrante;

    private String nome;

    private String especialidade;

    public Palestrante() {
    }

    public Palestrante(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public Long getIdPalestrante() {
        return idPalestrante;
    }

    public void setIdPalestrante(Long idPalestrante) {
        this.idPalestrante = idPalestrante;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return "Palestrante [idPalestrante=" + idPalestrante 
                + ", nome=" + nome 
                + ", especialidade=" + especialidade + "]";
    }
}