public class SalarioProfessor extends Rendimento {
    private int titulacao;

    public SalarioProfessor(String descricao, double valorBase, int quantidade, int titulacao) {
        super(descricao, valorBase, quantidade); //Chama o construtor de Rendimento
        this.titulacao = titulacao;
    }

    @Override
    public double calcularValor() {
        switch (titulacao) {
            case 2: return valorBase * 1.2; //Mestrado
            case 3: return valorBase * 1.4; //Doutorado
            default:
                return valorBase; //Graduação
        }
    }
}