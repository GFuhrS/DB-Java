package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

@Entity
@SequenceGenerator(name = "seq_cronograma", sequenceName = "seq_cronograma", allocationSize = 1)
public class Cronograma implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cronograma")
    private Long idCronograma;

    private LocalDate dataInicio;

    private LocalDate dataFim;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_cronograma")
    private List<Atividade> atividades = new ArrayList<>();

    public Cronograma() {
    }

    public Cronograma(LocalDate dataInicio, LocalDate dataFim) {
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public Long getIdCronograma() {
        return idCronograma;
    }

    public void setIdCronograma(Long idCronograma) {
        this.idCronograma = idCronograma;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public List<Atividade> getAtividades() {
        return atividades;
    }

    public void setAtividades(List<Atividade> atividades) {
        this.atividades = atividades;
    }

    @Override
    public String toString() {
        return "Cronograma [idCronograma=" + idCronograma 
                + ", dataInicio=" + dataInicio 
                + ", dataFim=" + dataFim + "]";
    }
}

  