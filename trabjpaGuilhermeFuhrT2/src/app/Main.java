package app;

import java.time.*;
import java.util.*;
import dao.CronogramaDAO;
import dao.EventoDAO;
import dao.InscricaoDAO;
import entidades.*;
import enums.*;
import util.JPAUtil;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static EventoDAO eventoDAO = new EventoDAO();
    private static InscricaoDAO inscricaoDAO = new InscricaoDAO();
    private static CronogramaDAO cronogramaDAO = new CronogramaDAO();

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n MENU =");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Listar eventos e itens associados");
            System.out.println("3 - Pesquisar evento por nome");
            System.out.println("4 - Listar inscrições e participantes");
            System.out.println("5 - Listar cronogramas e atividades");
            System.out.println("6 - Excluir cronograma");
            System.out.println("0 - Sair");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarEvento();
                    break;

                case 2:
                    listarEventos();
                    break;

                case 3:
                    pesquisarEventoPorNome();
                    break;

                case 4:
                    listarInscricoesEParticipantes();
                    break;

                case 5:
                    listarCronogramasEAtividades();
                    break;

                case 6:
                    excluirCronograma();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    JPAUtil.fechar();
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }

    private static void cadastrarEvento() {

        System.out.println("\n CADASTRAR EVENTO ");
        System.out.println("1 - Palestra");
        System.out.println("2 - Oficina");

        int tipoEvento;

        do {
            tipoEvento = lerInteiro("Tipo do evento: ");

            if (tipoEvento != 1 && tipoEvento != 2) {
                System.out.println("Tipo inválido. Digite 1 para Palestra ou 2 para Oficina.");
            }

        } while (tipoEvento != 1 && tipoEvento != 2);

        System.out.print("Nome do evento: ");
        String nome = sc.nextLine();

        LocalDate duracao = lerData("Data do evento (AAAA-MM-DD): ");

        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        int capacidadeMaxima = lerInteiro("Capacidade máxima: ");

        Evento evento;

        if (tipoEvento == 1) {

            int tempo = lerInteiro("Tempo da palestra em minutos: ");

            Palestra palestra = new Palestra(
                    nome,
                    duracao,
                    StatusEvento.PLANEJADO,
                    descricao,
                    capacidadeMaxima,
                    tempo
            );

            System.out.print("Nome do palestrante: ");
            String nomePalestrante = sc.nextLine();

            System.out.print("Especialidade do palestrante: ");
            String especialidade = sc.nextLine();

            Palestrante palestrante = new Palestrante(nomePalestrante, especialidade);
            palestra.getPalestrantes().add(palestrante);

            evento = palestra;

        } else {

            Oficina oficina = new Oficina(
                    nome,
                    duracao,
                    StatusEvento.PLANEJADO,
                    descricao,
                    capacidadeMaxima
            );

            System.out.print("Informe um material da oficina: ");
            String material = sc.nextLine();

            oficina.getMateriais().add(material);

            evento = oficina;
        }

        Cronograma cronograma = criarCronograma();
        evento.setCronograma(cronograma);

        Inscricao inscricao = criarInscricao(evento);
        evento.getInscricoes().add(inscricao);

        if (eventoDAO.salvar(evento)) {
            System.out.println("Evento cadastrado com sucesso!");
        } else {
            System.out.println("Erro ao cadastrar evento.");
        }
    }

    private static Cronograma criarCronograma() {

        System.out.println("\n CRONOGRAMA ");

        LocalDate dataInicio = lerData("Data de início (AAAA-MM-DD): ");
        LocalDate dataFim = lerData("Data de fim (AAAA-MM-DD): ");

        Cronograma cronograma = new Cronograma(dataInicio, dataFim);

        System.out.println("\n===== ATIVIDADE DO CRONOGRAMA =====");

        System.out.print("Nome da atividade: ");
        String nomeAtividade = sc.nextLine();

        LocalDateTime dataHoraInicio = lerDataHora("Data e hora de início (AAAA-MM-DDTHH:MM): ");
        LocalDateTime dataHoraFim = lerDataHora("Data e hora de fim (AAAA-MM-DDTHH:MM): ");

        System.out.print("Responsável: ");
        String responsavel = sc.nextLine();

        Atividade atividade = new Atividade(
                nomeAtividade,
                dataHoraInicio,
                dataHoraFim,
                StatusAtividade.PLANEJADA,
                responsavel
        );

        cronograma.getAtividades().add(atividade);

        return cronograma;
    }

    private static Inscricao criarInscricao(Evento evento) {

        System.out.println("\n INSCRIÇÃO ");

        System.out.print("Nome do participante: ");
        String nomeParticipante = sc.nextLine();

        System.out.print("E-mail do participante: ");
        String email = sc.nextLine();

        Participante participante = new Participante(
                nomeParticipante,
                TipoParticipante.ALUNO,
                LocalDate.now()
        );

        participante.getEmail().add(email);

        Inscricao inscricao = new Inscricao(
                LocalDate.now(),
                StatusInscricao.CONFIRMADA,
                participante,
                evento
        );

        return inscricao;
    }

    private static void listarEventos() {

        System.out.println("\n LISTA DE EVENTOS ");

        List<Evento> eventos = eventoDAO.buscarTodos();

        if (eventos == null || eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }

        for (Evento evento : eventos) {
            imprimirEventoCompleto(evento);
        }
    }

    private static void pesquisarEventoPorNome() {

        System.out.println("\n PESQUISAR EVENTO POR NOME ");

        System.out.print("Digite o nome ou parte do nome do evento: ");
        String nome = sc.nextLine();

        List<Evento> eventos = eventoDAO.buscarPorNome(nome);

        if (eventos == null || eventos.isEmpty()) {
            System.out.println("Nenhum evento encontrado com esse nome.");
            return;
        }

        for (Evento evento : eventos) {
            imprimirEventoCompleto(evento);
        }
    }

    private static void listarInscricoesEParticipantes() {

        System.out.println("\n===== INSCRIÇÕES E PARTICIPANTES =====");

        List<Inscricao> inscricoes = inscricaoDAO.buscarTodos();

        if (inscricoes == null || inscricoes.isEmpty()) {
            System.out.println("Nenhuma inscrição cadastrada.");
            return;
        }

        for (Inscricao inscricao : inscricoes) {
            System.out.println("\n-----------------------------------");
            System.out.println("Inscrição ID: " + inscricao.getIdInscricao());
            System.out.println("Data: " + inscricao.getData());
            System.out.println("Situação: " + inscricao.getSituacao());

            if (inscricao.getParticipante() != null) {
                Participante participante = inscricao.getParticipante();

                System.out.println("Participante:");
                System.out.println("Nome: " + participante.getNome());
                System.out.println("Tipo: " + participante.getTipo());
                System.out.println("Data cadastro: " + participante.getDataCadastro());

                System.out.println("E-mails:");

                if (participante.getEmail() == null || participante.getEmail().isEmpty()) {
                    System.out.println("- Nenhum e-mail cadastrado.");
                } else {
                    for (String email : participante.getEmail()) {
                        System.out.println("- " + email);
                    }
                }
            }

            if (inscricao.getEvento() != null) {
                System.out.println("Evento: " + inscricao.getEvento().getNome());
            }
        }
    }

    private static void listarCronogramasEAtividades() {

        System.out.println("\n CRONOGRAAS E ATIVIDADES ");

        List<Cronograma> cronogramas = cronogramaDAO.buscarTodos();

        if (cronogramas == null || cronogramas.isEmpty()) {
            System.out.println("Nenhum cronograma cadastrado.");
            return;
        }

        for (Cronograma cronograma : cronogramas) {
            System.out.println("\n-----------------------------------");
            System.out.println(cronograma);

            System.out.println("Atividades:");

            if (cronograma.getAtividades() == null || cronograma.getAtividades().isEmpty()) {
                System.out.println("- Nenhuma atividade cadastrada.");
            } else {
                for (Atividade atividade : cronograma.getAtividades()) {
                    System.out.println("- " + atividade);
                }
            }
        }
    }

    private static void excluirCronograma() {

        System.out.println("\n EXCLUIR CRONOGRAMA ");

        listarCronogramasEAtividades();

        Long id = lerLong("Digite o ID do cronograma que deseja excluir: ");

        if (cronogramaDAO.remover(id)) {
            System.out.println("Cronograma excluído com sucesso!");
        } else {
            System.out.println("Erro ao excluir cronograma.");
        }
    }

    private static void imprimirEventoCompleto(Evento evento) {

    System.out.println("\n-----------------------------------");
    System.out.println("Evento ID: " + evento.getIdEvento());
    System.out.println("Nome: " + evento.getNome());
    System.out.println("Data: " + evento.getDuracao());
    System.out.println("Situação: " + evento.getSituacao());
    System.out.println("Descrição: " + evento.getDescricao());
    System.out.println("Capacidade máxima: " + evento.getCapacidadeMaxima());

    if (evento instanceof Palestra) {
        Palestra palestra = (Palestra) evento;

        System.out.println("Tipo: Palestra");
        System.out.println("Tempo: " + palestra.getTempo() + " minutos");

        System.out.println("Palestrantes:");

        if (palestra.getPalestrantes() == null || palestra.getPalestrantes().isEmpty()) {
            System.out.println("- Nenhum palestrante cadastrado.");
        } else {
            for (Palestrante p : palestra.getPalestrantes()) {
                System.out.println("- " + p.getNome() + " | Especialidade: " + p.getEspecialidade());
            }
        }

    } else if (evento instanceof Oficina) {
        Oficina oficina = (Oficina) evento;

        System.out.println("Tipo: Oficina");
        System.out.println("Materiais:");

        if (oficina.getMateriais() == null || oficina.getMateriais().isEmpty()) {
            System.out.println("- Nenhum material cadastrado.");
        } else {
            for (String material : oficina.getMateriais()) {
                System.out.println("- " + material);
            }
        }
    }

    if (evento.getCronograma() != null) {
        System.out.println("\nCronograma:");
        System.out.println("ID: " + evento.getCronograma().getIdCronograma());
        System.out.println("Data início: " + evento.getCronograma().getDataInicio());
        System.out.println("Data fim: " + evento.getCronograma().getDataFim());

        System.out.println("Atividades:");

        if (evento.getCronograma().getAtividades() == null || evento.getCronograma().getAtividades().isEmpty()) {
            System.out.println("- Nenhuma atividade cadastrada.");
        } else {
            for (Atividade atividade : evento.getCronograma().getAtividades()) {
                System.out.println("- " + atividade.getNome());
                System.out.println("  Início: " + atividade.getDataHoraInicio());
                System.out.println("  Fim: " + atividade.getDataHoraFim());
                System.out.println("  Situação: " + atividade.getSituacao());
                System.out.println("  Responsável: " + atividade.getResponsavel());
            }
        }
    }

    System.out.println("\nInscrições:");

    if (evento.getInscricoes() == null || evento.getInscricoes().isEmpty()) {
        System.out.println("- Nenhuma inscrição cadastrada.");
    } else {
        for (Inscricao inscricao : evento.getInscricoes()) {
            System.out.println("- Inscrição ID: " + inscricao.getIdInscricao());
            System.out.println("  Data: " + inscricao.getData());
            System.out.println("  Situação: " + inscricao.getSituacao());

            if (inscricao.getParticipante() != null) {
                Participante participante = inscricao.getParticipante();

                System.out.println("  Participante: " + participante.getNome());
                System.out.println("  Tipo: " + participante.getTipo());
                System.out.println("  Data cadastro: " + participante.getDataCadastro());

                System.out.println("  E-mails:");

                if (participante.getEmail() == null || participante.getEmail().isEmpty()) {
                    System.out.println("  - Nenhum e-mail cadastrado.");
                } else {
                    for (String email : participante.getEmail()) {
                        System.out.println("  - " + email);
                    }
                }
            }
        }
    }
}
    private static int lerInteiro(String mensagem) {

        while (true) {
            try {
                System.out.print(mensagem);
                String entrada = sc.nextLine().trim();

                entrada = entrada.replaceAll("[^0-9-]", "");

                if (entrada.isEmpty()) {
                    throw new NumberFormatException();
                }

                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.println("Digite apenas um número. Exemplo: 10");
            }
        }
    }

    private static Long lerLong(String mensagem) {

        while (true) {
            try {
                System.out.print(mensagem);
                String entrada = sc.nextLine().trim();

                entrada = entrada.replaceAll("[^0-9-]", "");

                if (entrada.isEmpty()) {
                    throw new NumberFormatException();
                }

                return Long.parseLong(entrada);

            } catch (NumberFormatException e) {
                System.out.println("Digite apenas um número. Exemplo: 1");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {

        while (true) {
            try {
                System.out.print(mensagem);
                String entrada = sc.nextLine().trim();

                return LocalDate.parse(entrada);

            } catch (Exception e) {
                System.out.println("Data inválida. Use o formato AAAA-MM-DD. Exemplo: 2026-06-10");
            }
        }
    }

    private static LocalDateTime lerDataHora(String mensagem) {

        while (true) {
            try {
                System.out.print(mensagem);
                String entrada = sc.nextLine().trim();

                entrada = entrada.replace(" ", "T");

                return LocalDateTime.parse(entrada);

            } catch (Exception e) {
                System.out.println("Data/hora inválida. Use o formato AAAA-MM-DDTHH:MM. Exemplo: 2026-06-10T19:00");
            }
        }
    }
}