import java.util.ArrayList;
import java.util.List;

public abstract class Pessoa {
    protected String nome;
    protected String cpf;
    protected Endereco endereco;
    protected List<Rendimento> rendimentos = new ArrayList<>();

    public Pessoa(String nome, String cpf, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    public void adicionarRendimento(Rendimento r) {
        rendimentos.add(r);
    }

    public abstract void mostrarDados();
}