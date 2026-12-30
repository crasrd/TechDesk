
package Model;

public class Usuario {

    private String nome;
    private int id;

    // Construtor padrão
    public Usuario() {
        this.nome = "Não informado";
        this.id = 0;
    }

    // Construtor parametrizado
    public Usuario(String nome, int id) {
        setNome(nome);
        setId(id);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                "O nome não pode ser vazio."
            );
        }

        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                "O ID deve ser maior que zero."
            );
        }

        this.id = id;
    }

    public String exibirInformacoes() {
        return "ID: " + id + " | Nome: " + nome;
    }
}
