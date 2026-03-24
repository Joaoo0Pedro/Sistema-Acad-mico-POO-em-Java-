public class Bolsa extends Rendimento {
    private int tipo;

    public Bolsa(String descricao, double valorBase, int quantidade, int tipo) {
        super(descricao, valorBase, quantidade); //Chama o construtor de Rendimento
        this.tipo = tipo;
    }

    @Override
    public double calcularValor() {
        switch(tipo){
            case 2: return valorBase * 1.5; //Parcial
            default:
                return valorBase; //Integral
        }
    }
}