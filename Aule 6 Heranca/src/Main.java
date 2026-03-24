import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner Texto = new Scanner(System.in); //É

    //Pede os dados da pessoa
    System.out.print("Digite seu nome: ");
    String nome = Texto.nextLine(); //Lê a linha digitada
    System.out.print("Digite seu CPF: ");
    String cpf = Texto.nextLine();  //Lê a linha digitada

    //Pede os dados do endereço
    System.out.println("Preencha com os dados de sua moradia: ");
    System.out.print("Rua: ");
    String rua = Texto.nextLine();  //Lê a linha digitada
    System.out.print("Cidade: ");
    String cidade = Texto.nextLine();  //Lê a linha digitada
    System.out.print("UF: ");
    String uf = Texto.nextLine();  //Lê a linha digitada
    System.out.print("CEP: ");
    String cep = Texto.nextLine();  //Lê a linha digitada
    Endereco end = new Endereco(rua, cidade, uf, cep);

    //Qual pessoa
    System.out.println("Escolha um tipo de Pessoa: 1 = Aluno, 2 = Professor, 3 = Técnico");
    int tipoPessoa = Texto.nextInt();
    Texto.nextLine(); //Pula a linha ou nova linha

    Pessoa pessoa = null;  //Declarar a variável pessoa do tipo Pessoa, null, pois o tipo ainda vai ser escolhido (não sabe o ipo)

    //Aluno
    if (tipoPessoa == 1) {
      System.out.print("Matrícula: ");
      String matricula = Texto.nextLine();
      System.out.print("Curso: ");
      String curso = Texto.nextLine();
      pessoa = new Aluno(nome, cpf, end, matricula, curso);

      //Professor
    } else if (tipoPessoa == 2) {
      System.out.print("SIAPE: ");
      String siape = Texto.nextLine();
      System.out.print("Área: ");
      String area = Texto.nextLine();
      pessoa = new Professor(nome, cpf, end, siape, area);

    } else {  //Tecnico
      System.out.print("Registro: ");
      String registro = Texto.nextLine();
      System.out.print("Setor: ");
      String setor = Texto.nextLine();
      pessoa = new Tecnico(nome, cpf, end, registro, setor);
    }

    //Adicionar rendimentos usando loop do/while
    String no; //Declarando variável para controlar o loop

    do {
      System.out.println("Adicionar Rendimento: 1=Bolsa, 2=Salário Professor, 3=Salário Técnico");
      int op = Texto.nextInt(); //Lê opção de rendimento
      Texto.nextLine(); //Pula a linha ou nova linha
      System.out.print("Descrição: ");
      String desc = Texto.nextLine();
      System.out.print("Valor base: ");
      double valorBase = Texto.nextDouble(); //Valor base do rendimento
      System.out.print("Quantidade: ");
      int qtd = Texto.nextInt(); //Quantas vezes será aplicado
      Texto.nextLine(); //Pula a linha ou nova linha

      switch(op) {
        case 1:
          System.out.print("Tipo de Bolsa (1=Integral, 2=Parcial): ");
          int tipoBolsa = Texto.nextInt();
          Texto.nextLine(); //Pula a linha ou nova linha
          pessoa.adicionarRendimento(new Bolsa(desc, valorBase, qtd, tipoBolsa));
          break;
        case 2:
          System.out.print("Titulação (1=Grad, 2=Mestrado, 3=Doutorado): ");
          int titulacao = Texto.nextInt();
          Texto.nextLine(); //Pula a linha ou nova linha
          pessoa.adicionarRendimento(new SalarioProfessor(desc, valorBase, qtd, titulacao));
          break;
        case 3:
          System.out.print("Nível (1=Júnior, 2=Pleno, 3=Sênior): ");
          int nivel = Texto.nextInt();
          Texto.nextLine(); //Pula a linha ou nova linha
          pessoa.adicionarRendimento(new SalarioTecnico(desc, valorBase, qtd, nivel));
          break;
      }

      no = Texto.nextLine();
    } while(no.equalsIgnoreCase("Texto"));  //Repete o loop enquanto o usuário digitar "Texto"

    //Mostra resumo
    pessoa.mostrarDados(); //Chama metodo que mostra: dados da pessoa + endereço + dados específicos

    //Mostra endereco
    System.out.println("Endereço:");
    end.mostrarEndereco();  // vai mostrar linha por linha

    System.out.println("\nRendimentos:");
    double total = 0;

    //lista de rendimentos da pessoa
    for (Rendimento r : pessoa.rendimentos) {
      r.mostrarRendimento(); //Mostra descrição, valor base, valor calculado, subtotal
      System.out.println("------------------");
      total = total + r.subtotal(); //Soma subtotal de cada rendimento
    }
    System.out.println("TOTAL GERAL: " + total); //Mostra total de todos os rendimentos

    Texto.close(); //Fecha Scanner
  }
}