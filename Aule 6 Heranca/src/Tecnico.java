public class Tecnico extends Pessoa {
    private String registro;
    private String setor;

    public Tecnico(String nome, String cpf, Endereco endereco, String registro, String setor) {
        super(nome, cpf, endereco); //Chama o construtor de Pessoa
        this.registro = registro;
        this.setor = setor;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Técnico: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Registro: " + registro);
        System.out.println("Setor: " + setor);
        System.out.println("Endereço: " + endereco);
    }
}