
package Model;

public class Tecnico extends Usuario {

    private String especialidade;

    // Construtor padrão
    public Tecnico() {
        super();
        this.especialidade = "Não informada";
    }

    // Construtor parametrizado
    public Tecnico(String nome, int id, String especialidade) {
        super(nome, id);
        setEspecialidade(especialidade);
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        if (especialidade == null || especialidade.isBlank()) {
            throw new IllegalArgumentException(
                "A especialidade não pode ser vazia."
            );
        }

        this.especialidade = especialidade;
    }

    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes()
            + " | Perfil: Técnico"
            + " | Especialidade: " + especialidade;
    }
}
