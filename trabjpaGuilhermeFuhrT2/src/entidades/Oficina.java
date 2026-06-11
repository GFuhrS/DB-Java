package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import enums.StatusEvento;

@Entity
@PrimaryKeyJoinColumn(name = "id_oficina", referencedColumnName = "idEvento")
public class Oficina extends Evento implements Serializable {

    private static final long serialVersionUID = 1L;

    @ElementCollection
    @CollectionTable(
        name = "oficina_materiais",
        joinColumns = @JoinColumn(name = "id_oficina")
    )
    @Column(name = "material")
    private List<String> materiais = new ArrayList<>();

    public Oficina() {
    }

    public Oficina(String nome, LocalDate duracao, StatusEvento situacao, String descricao, int capacidadeMaxima) {
        super(nome, duracao, situacao, descricao, capacidadeMaxima);
    }

    public List<String> getMateriais() {
        return materiais;
    }

    public void setMateriais(List<String> materiais) {
        this.materiais = materiais;
    }

    @Override
    public String toString() {
        return super.toString() + " Oficina [materiais=" + materiais + "]";
    }
}