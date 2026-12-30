
package Model;

public class Solicitante extends Usuario {

    private String setor;

    // Construtor padrão
    public Solicitante() {
        super();
        this.setor = "Não informado";
    }

    // Construtor parametrizado
    public Solicitante(String nome, int id, String setor) {
        super(nome, id);
        setSetor(setor);
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        if (setor == null || setor.isBlank()) {
            throw new IllegalArgumentException(
                "O setor não pode ser vazio."
            );
        }

        this.setor = setor;
    }

    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes()
            + " | Perfil: Solicitante"
            + " | Setor: " + setor;
    }
}

