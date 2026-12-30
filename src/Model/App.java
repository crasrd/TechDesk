
package Model;

import java.util.Scanner;
import java.util.NoSuchElementException;

import Service.SistemaChamados;
import Util.Logger;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SistemaChamados sistema = new SistemaChamados();

        int opcao = -1;

        exibirIdentificacao();

        Logger.registrar("Sistema inicializado.");

        try {
            do {

                exibirMenu();

                try {

                    opcao = lerInteiro(scanner, "Escolha uma opção: ");

                    switch (opcao) {

                        case 1:
                            cadastrarUsuario(scanner, sistema);
                            break;

                        case 2:
                            listarUsuarios(sistema);
                            break;

                        case 3:
                            abrirChamado(scanner, sistema);
                            break;

                        case 4:
                            listarChamados(sistema);
                            break;

                        case 5:
                            alterarStatus(scanner, sistema);
                            break;

                        case 6:
                            atribuirTecnico(scanner, sistema);
                            break;

                        case 7:
                            buscarChamado(scanner, sistema);
                            break;

                        case 8:
                            removerChamado(scanner, sistema);
                            break;

                        case 9:
                            System.out.println(sistema.gerarRelatorio());
                            break;

                        case 0:
                            System.out.println("Sistema encerrado com sucesso!");
                            break;

                        default:
                            throw new IllegalArgumentException(
                                "Opção inválida."
                            );
                    }

                } catch (IllegalArgumentException | IllegalStateException e) {

                    System.out.println("\nErro tratado: " + e.getMessage());

                    Logger.registrar("Erro tratado: " + e.getMessage());
                }

            } while (opcao != 0);

        } catch (NoSuchElementException e) {

            System.out.println("Entrada de dados encerrada.");
            Logger.registrar("Entrada de dados encerrada.");

        } finally {

            Logger.registrar("Sistema encerrado.");
            scanner.close();
        }
    }

    // Identificação obrigatória da avaliação
    private static void exibirIdentificacao() {

        System.out.println("========================================");
        System.out.println("TECHDESK - SISTEMA DE CHAMADOS");
        System.out.println("DISCIPLINA: POO EM JAVA");
        System.out.println("ALUNO: Charles Rodrigo Alves de Souza");
        System.out.println("ID ENTREGA: TUTORIAL-2026-CHARLES");
        System.out.println("========================================");
    }

    // Menu principal
    private static void exibirMenu() {

        System.out.println("\n========== MENU PRINCIPAL ==========");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("3 - Abrir chamado");
        System.out.println("4 - Listar chamados");
        System.out.println("5 - Alterar status");
        System.out.println("6 - Atribuir técnico");
        System.out.println("7 - Buscar chamado");
        System.out.println("8 - Remover chamado");
        System.out.println("9 - Exibir relatório");
        System.out.println("0 - Encerrar sistema");
        System.out.println("====================================");
    }

    // Leitura de números com tratamento de erro
    private static int lerInteiro(Scanner scanner, String mensagem) {

        System.out.print(mensagem);

        try {
            return Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                "Digite um número inteiro válido."
            );
        }
    }

    // Leitura de textos
    private static String lerTexto(Scanner scanner, String mensagem) {

        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    // Cadastro de usuários
    private static void cadastrarUsuario(
            Scanner scanner, SistemaChamados sistema) {

        System.out.println("\n=== CADASTRO DE USUÁRIO ===");
        System.out.println("1 - Técnico");
        System.out.println("2 - Gerente");
        System.out.println("3 - Solicitante");

        int tipo = lerInteiro(scanner, "Tipo de usuário: ");

        if (tipo < 1 || tipo > 3) {
            throw new IllegalArgumentException(
                "Tipo de usuário inválido."
            );
        }

        int id = lerInteiro(scanner, "ID: ");
        String nome = lerTexto(scanner, "Nome: ");

        Usuario usuario;

        switch (tipo) {

            case 1:
                String especialidade =
                    lerTexto(scanner, "Especialidade: ");

                usuario = new Tecnico(nome, id, especialidade);
                break;

            case 2:
                String departamento =
                    lerTexto(scanner, "Departamento: ");

                usuario = new Gerente(nome, id, departamento);
                break;

            case 3:
                String setor =
                    lerTexto(scanner, "Setor: ");

                usuario = new Solicitante(nome, id, setor);
                break;

            default:
                throw new IllegalArgumentException(
                    "Tipo inválido."
                );
        }

        sistema.cadastrarUsuario(usuario);

        System.out.println("Usuário cadastrado com sucesso!");

        Logger.registrar(
            "Usuário criado: " + usuario.exibirInformacoes()
        );
    }

    // Listagem com demonstração de polimorfismo
    private static void listarUsuarios(SistemaChamados sistema) {

        System.out.println("\n=== USUÁRIOS CADASTRADOS ===");

        if (sistema.listarUsuarios().isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (Usuario usuario : sistema.listarUsuarios()) {
            System.out.println(usuario.exibirInformacoes());
        }
    }

    // Abertura de chamados
    private static void abrirChamado(
            Scanner scanner, SistemaChamados sistema) {

        System.out.println("\n=== ABERTURA DE CHAMADO ===");

        int idSolicitante =
            lerInteiro(scanner, "ID do solicitante: ");

        String titulo =
            lerTexto(scanner, "Título: ");

        String descricao =
            lerTexto(scanner, "Descrição: ");

        System.out.println("1 - Baixa");
        System.out.println("2 - Média");
        System.out.println("3 - Alta");
        System.out.println("4 - Crítica");

        int escolha = lerInteiro(scanner, "Prioridade: ");

        if (escolha < 1 || escolha > 4) {
            throw new IllegalArgumentException(
                "Prioridade inválida."
            );
        }

        Prioridade prioridade =
            Prioridade.values()[escolha - 1];

        Chamado chamado = sistema.abrirChamado(
            titulo, descricao, prioridade, idSolicitante
        );

        System.out.println("Chamado aberto com sucesso!");
        System.out.println("ID do chamado: " + chamado.getId());

        Logger.registrar(
            "Chamado aberto: " + chamado.getId()
            + " | " + chamado.getTitulo()
        );
    }

    // Listagem de chamados
    private static void listarChamados(SistemaChamados sistema) {

        System.out.println("\n=== CHAMADOS CADASTRADOS ===");

        if (sistema.listarChamados().isEmpty()) {
            System.out.println("Nenhum chamado cadastrado.");
            return;
        }

        for (Chamado chamado : sistema.listarChamados()) {
            System.out.println(chamado.exibirInformacoes());
            System.out.println("--------------------------------");
        }
    }

    // Alteração de status
    private static void alterarStatus(
            Scanner scanner, SistemaChamados sistema) {

        int id = lerInteiro(scanner, "ID do chamado: ");

        System.out.println("1 - Aberto");
        System.out.println("2 - Em atendimento");
        System.out.println("3 - Resolvido");
        System.out.println("4 - Cancelado");

        int escolha = lerInteiro(scanner, "Novo status: ");

        if (escolha < 1 || escolha > 4) {
            throw new IllegalArgumentException(
                "Status inválido."
            );
        }

        Status status = Status.values()[escolha - 1];

        sistema.alterarStatus(id, status);

        System.out.println("Status alterado com sucesso!");

        Logger.registrar(
            "Status alterado: chamado " + id + " | " + status
        );
    }

    // Atribuição de técnico
    private static void atribuirTecnico(
            Scanner scanner, SistemaChamados sistema) {

        int idChamado =
            lerInteiro(scanner, "ID do chamado: ");

        int idTecnico =
            lerInteiro(scanner, "ID do técnico: ");

        sistema.atribuirTecnico(idChamado, idTecnico);

        System.out.println("Técnico atribuído com sucesso!");

        Logger.registrar(
            "Técnico " + idTecnico
            + " atribuído ao chamado " + idChamado
        );

        Logger.registrar(
            "Status alterado: chamado " + idChamado
            + " | EM_ATENDIMENTO"
        );
    }

    // Busca de chamado
    private static void buscarChamado(
            Scanner scanner, SistemaChamados sistema) {

        int id = lerInteiro(scanner, "ID do chamado: ");

        Chamado chamado = sistema.buscarChamado(id);

        System.out.println(chamado.exibirInformacoes());
    }

    // Remoção de chamado
    private static void removerChamado(
            Scanner scanner, SistemaChamados sistema) {

        int id = lerInteiro(scanner, "ID do chamado: ");

        sistema.removerChamado(id);

        System.out.println("Chamado removido com sucesso!");

        Logger.registrar("Chamado removido: " + id);
    }
}

