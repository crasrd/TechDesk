
package Service;

import java.util.ArrayList;

import Model.Usuario;
import Model.Tecnico;
import Model.Chamado;
import Model.Status;
import Model.Prioridade;

public class SistemaChamados {

    private ArrayList<Usuario> usuarios;
    private ArrayList<Chamado> chamados;
    private int proximoId;

    // Construtor padrão
    public SistemaChamados() {
        usuarios = new ArrayList<>();
        chamados = new ArrayList<>();
        proximoId = 1;
    }

    // Cadastrar usuário
    public void cadastrarUsuario(Usuario usuario) {

        if (usuario == null || usuario.getId() <= 0) {
            throw new IllegalArgumentException(
                "Usuário inválido."
            );
        }

        for (Usuario u : usuarios) {
            if (u.getId() == usuario.getId()) {
                throw new IllegalArgumentException(
                    "Já existe um usuário com esse ID."
                );
            }
        }

        usuarios.add(usuario);
    }

    // Buscar usuário pelo ID
    public Usuario buscarUsuario(int id) {

        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }

        throw new IllegalArgumentException(
            "Usuário não encontrado."
        );
    }

    // Listar usuários
    public ArrayList<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }

    // Abrir chamado
    public Chamado abrirChamado(
            String titulo,
            String descricao,
            Prioridade prioridade,
            int idSolicitante) {

        Usuario solicitante = buscarUsuario(idSolicitante);

        Chamado chamado = new Chamado(
            proximoId,
            titulo,
            descricao,
            prioridade,
            solicitante
        );

        chamados.add(chamado);
        proximoId++;

        return chamado;
    }

    // Buscar chamado pelo ID
    public Chamado buscarChamado(int id) {

        for (Chamado chamado : chamados) {
            if (chamado.getId() == id) {
                return chamado;
            }
        }

        throw new IllegalArgumentException(
            "Chamado não encontrado."
        );
    }

    // Listar chamados
    public ArrayList<Chamado> listarChamados() {
        return new ArrayList<>(chamados);
    }

    // Atribuir técnico ao chamado
    public void atribuirTecnico(
            int idChamado, int idTecnico) {

        Chamado chamado = buscarChamado(idChamado);
        Usuario usuario = buscarUsuario(idTecnico);

        if (!(usuario instanceof Tecnico)) {
            throw new IllegalArgumentException(
                "O usuário selecionado não é um técnico."
            );
        }

        if (chamado.getStatus() == Status.RESOLVIDO
                || chamado.getStatus() == Status.CANCELADO) {
            throw new IllegalStateException(
                "O chamado já foi encerrado."
            );
        }

        chamado.setTecnico((Tecnico) usuario);
        chamado.setStatus(Status.EM_ATENDIMENTO);
    }

    // Alterar status
    public void alterarStatus(int idChamado, Status status) {

        Chamado chamado = buscarChamado(idChamado);

        if (status == null) {
            throw new IllegalArgumentException(
                "Status inválido."
            );
        }

        if (chamado.getStatus() == Status.RESOLVIDO
                || chamado.getStatus() == Status.CANCELADO) {
            throw new IllegalStateException(
                "O chamado já foi encerrado."
            );
        }

        if ((status == Status.EM_ATENDIMENTO
                || status == Status.RESOLVIDO)
                && chamado.getTecnico() == null) {

            throw new IllegalStateException(
                "É necessário atribuir um técnico."
            );
        }

        chamado.setStatus(status);
    }

    // Remover chamado
    public void removerChamado(int id) {
        Chamado chamado = buscarChamado(id);
        chamados.remove(chamado);
    }

    // Gerar relatório
    public String gerarRelatorio() {

        int abertos = 0;
        int emAtendimento = 0;
        int resolvidos = 0;
        int cancelados = 0;

        for (Chamado chamado : chamados) {

            switch (chamado.getStatus()) {
                case ABERTO:
                    abertos++;
                    break;

                case EM_ATENDIMENTO:
                    emAtendimento++;
                    break;

                case RESOLVIDO:
                    resolvidos++;
                    break;

                case CANCELADO:
                    cancelados++;
                    break;
            }
        }

        return "\n=== RELATÓRIO TECHDESK ==="
            + "\nTotal de usuários: " + usuarios.size()
            + "\nTotal de chamados: " + chamados.size()
            + "\nAbertos: " + abertos
            + "\nEm atendimento: " + emAtendimento
            + "\nResolvidos: " + resolvidos
            + "\nCancelados: " + cancelados;
    }
}
