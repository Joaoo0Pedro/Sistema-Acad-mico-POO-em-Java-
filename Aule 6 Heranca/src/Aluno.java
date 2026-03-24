public class Aluno extends Pessoa {
    private String matricula;
    private String curso;

    public Aluno(String nome, String cpf, Endereco endereco, String matricula, String curso) {
        super(nome, cpf, endereco); //Chama o construtor de Pessoa
        this.matricula = matricula;
        this.curso = curso;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Aluno: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
        System.out.println("Endereço: " + endereco);
    }
}