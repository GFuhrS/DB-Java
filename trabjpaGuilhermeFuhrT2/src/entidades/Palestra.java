package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import enums.StatusEvento;

@Entity
@PrimaryKeyJoinColumn(name = "id_palestra", referencedColumnName = "idEvento")
public class Palestra extends Evento implements Serializable {

    private static final long serialVersionUID = 1L;

    private int tempo;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "palestra_palestrante",
        joinColumns = @JoinColumn(name = "id_palestra"),
        inverseJoinColumns = @JoinColumn(name = "id_palestrante")
    )
    private List<Palestrante> palestrantes = new ArrayList<>();

    public Palestra() {
    }

    public Palestra(String nome, LocalDate duracao, StatusEvento situacao, String descricao, int capacidadeMaxima, int tempo) {
        super(nome, duracao, situacao, descricao, capacidadeMaxima);
        this.tempo = tempo;
    }

    public int getTempo() {
        return tempo;
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    public List<Palestrante> getPalestrantes() {
        return palestrantes;
    }

    public void setPalestrantes(List<Palestrante> palestrantes) {
        this.palestrantes = palestrantes;
    }

    @Override
    public String toString() {
        return super.toString() + " Palestra [tempo=" + tempo + "]";
    }
}