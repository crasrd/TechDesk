
package Model;

public class Chamado {

    private int id;
    private String titulo;
    private String descricao;
    private Status status;
    private Prioridade prioridade;
    private Usuario solicitante;
    private Tecnico tecnico;

    // Construtor padrão
    public Chamado() {
        this.status = Status.ABERTO;
        this.prioridade = Prioridade.MEDIA;
    }

    // Construtor parametrizado
    public Chamado(int id, String titulo, String descricao,
                   Prioridade prioridade, Usuario solicitante) {

        setId(id);
        setTitulo(titulo);
        setDescricao(descricao);
        setPrioridade(prioridade);
        setSolicitante(solicitante);

        this.status = Status.ABERTO;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException(
                "O título não pode ser vazio."
            );
        }
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException(
                "A descrição não pode ser vazia."
            );
        }
        this.descricao = descricao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status inválido.");
        }
        this.status = status;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        if (prioridade == null) {
            throw new IllegalArgumentException("Prioridade inválida.");
        }
        this.prioridade = prioridade;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Usuario solicitante) {
        if (solicitante == null) {
            throw new IllegalArgumentException(
                "O chamado precisa de um solicitante."
            );
        }
        this.solicitante = solicitante;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public void setTecnico(Tecnico tecnico) {
        if (tecnico == null) {
            throw new IllegalArgumentException("Técnico inválido.");
        }
        this.tecnico = tecnico;
    }

    public String exibirInformacoes() {

        return "\nChamado: " + id
            + "\nTítulo: " + titulo
            + "\nDescrição: " + descricao
            + "\nStatus: " + status
            + "\nPrioridade: " + prioridade
            + "\nSolicitante: " 
            + (solicitante == null
                ? "Não informado" : solicitante.getNome())
            + "\nTécnico: "
            + (tecnico == null
                ? "Não atribuído" : tecnico.getNome());
    }
}
