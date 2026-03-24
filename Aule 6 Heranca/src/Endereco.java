public class Endereco {
    String rua;
    String cidade;
    String UF;
    String CEP;

    public Endereco(String rua, String cidade, String UF, String CEP){
        this.rua = rua;
        this.cidade = cidade;
        this.UF = UF;
        this.CEP = CEP;
    }

    public void mostrarEndereco(){
        System.out.println("Rua: " + rua);
        System.out.println("Cidade: " + cidade);
        System.out.println("UF: " + UF);
        System.out.println("CEP: " + CEP);
    }
}
