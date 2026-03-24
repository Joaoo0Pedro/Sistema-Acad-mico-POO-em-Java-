public class Professor extends Pessoa {
    private String SIAPE;
    private String area;

    public Professor(String nome, String cpf, Endereco endereco, String siape, String area) {
        super(nome, cpf, endereco); //Chama o construtor de Pessoa
        this.SIAPE = siape;
        this.area = area;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Professor: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("SIAPE: " + SIAPE);
        System.out.println("Área: " + area);
        System.out.println("Endereço: " + endereco);
    }
}