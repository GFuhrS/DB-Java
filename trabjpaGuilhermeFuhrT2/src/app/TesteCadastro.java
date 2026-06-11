package app;

import java.time.LocalDate;
import java.time.LocalDateTime;

import dao.EventoDAO;
import entidades.Atividade;
import entidades.Cronograma;
import entidades.Inscricao;
import entidades.Palestra;
import entidades.Palestrante;
import entidades.Participante;
import enums.StatusAtividade;
import enums.StatusEvento;
import enums.StatusInscricao;
import enums.TipoParticipante;

public class TesteCadastro {

    public static void main(String[] args) {

        // Criando uma palestra
        Palestra palestra = new Palestra(
                "Semana Acadêmica de Java",
                LocalDate.of(2026, 6, 10),
                StatusEvento.PLANEJADO,
                "Evento sobre Java, JPA e banco de dados",
                100,
                120
        );

        // Criando palestrante
        Palestrante palestrante = new Palestrante(
                "Professor João",
                "Java e Banco de Dados"
        );

        palestra.getPalestrantes().add(palestrante);

        // Criando cronograma
        Cronograma cronograma = new Cronograma(
                LocalDate.of(2026, 6, 10),
                LocalDate.of(2026, 6, 10)
        );

        // Criando atividade
        Atividade atividade = new Atividade(
                "Introdução ao JPA",
                LocalDateTime.of(2026, 6, 10, 19, 0),
                LocalDateTime.of(2026, 6, 10, 21, 0),
                StatusAtividade.PLANEJADA,
                "Professor João"
        );

        cronograma.getAtividades().add(atividade);

        palestra.setCronograma(cronograma);

        // Criando participante
        Participante participante = new Participante(
                "Guilherme Fuhr",
                TipoParticipante.ALUNO,
                LocalDate.now()
        );

        participante.getEmail().add("guilherme@email.com");

        // Criando inscrição
        Inscricao inscricao = new Inscricao(
                LocalDate.now(),
                StatusInscricao.CONFIRMADA,
                participante,
                palestra
        );

        palestra.getInscricoes().add(inscricao);

        // Salvando no banco
        EventoDAO eventoDAO = new EventoDAO();

        if (eventoDAO.salvar(palestra)) {
            System.out.println("Evento salvo com sucesso!");
        } else {
            System.out.println("Erro ao salvar evento.");
        }
    }
}