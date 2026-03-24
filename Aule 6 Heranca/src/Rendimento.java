public abstract class Rendimento implements Calculos{
    protected String descricao;
    protected double valorBase;
    protected int quantidade;

    public Rendimento(String descricao, double valorBase, int quantidade) {
        this.descricao = descricao;
        this.valorBase = valorBase;
        this.quantidade = quantidade;
    }

    public abstract double calcularValor();

    public double subtotal() {
        return calcularValor() * quantidade;
    }

    public void mostrarRendimento() {
        System.out.println("Descrição: " + descricao);
        System.out.println("Valor Base: " + valorBase);
        System.out.println("Valor Calculado: " + calcularValor());
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Subtotal: " + subtotal());
    }
}