
package Model;

public class Gerente extends Usuario {

    private String departamento;

    // Construtor padrão
    public Gerente() {
        super();
        this.departamento = "Não informado";
    }

    // Construtor parametrizado
    public Gerente(String nome, int id, String departamento) {
        super(nome, id);
        setDepartamento(departamento);
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        if (departamento == null || departamento.isBlank()) {
            throw new IllegalArgumentException(
                "O departamento não pode ser vazio."
            );
        }

        this.departamento = departamento;
    }

    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes()
            + " | Perfil: Gerente"
            + " | Departamento: " + departamento;
    }
}

