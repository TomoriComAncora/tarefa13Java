import com.tarefa.lojava.*;
import java.util.Scanner;

public class Catalogo {
  private int opcao = 0;
  private String nomeproduto;
  private int quantidade;
  Scanner scanner = new Scanner(System.in);

  public void mostrarCatalogo() {
    System.out.println(
        "1 - Televisão\n2 - Rádio\n3 - Videogame\n4 - Celular\n5 - Tablet\n6 - Voltar");
    System.out.println("xxxxxxxxxxxxxxxxxxx");
  }

  public void adicionarProdutoAoCarrinho(Carrinho carrinho) {
    do {
      System.out.println("Escolha um item para adicionar no carrinho: ");
      opcao = scanner.nextInt();
      scanner.nextLine();
      switch (opcao) {
        case 1:
          System.out.println("Qual o nome da Televisão você quer? ");
          nomeproduto = scanner.nextLine();
          Televisao televisao = new Televisao(nomeproduto);
          System.out.println("Qual a quantidade: ");
          quantidade = scanner.nextInt();
          carrinho.adicionarProduto(televisao, quantidade);
          break;
        case 2:
          System.out.println("Qual o nome do Rádio você quer? ");
          nomeproduto = scanner.nextLine();
          Radio radio = new Radio(nomeproduto);
          System.out.println("Qual a quantidade: ");
          quantidade = scanner.nextInt();
          carrinho.adicionarProduto(radio, quantidade);
          break;
        case 3:
          System.out.println("Qual o nome do Videogame você quer? ");
          nomeproduto = scanner.nextLine();
          Videogame videogame = new Videogame(nomeproduto);
          System.out.println("Qual a quantidade: ");
          quantidade = scanner.nextInt();
          carrinho.adicionarProduto(videogame, quantidade);
          break;
        case 4:
          System.out.println("Qual o nome do Celular você quer? ");
          nomeproduto = scanner.nextLine();
          Celular celular = new Celular(nomeproduto);
          System.out.println("Qual a quantidade: ");
          quantidade = scanner.nextInt();
          carrinho.adicionarProduto(celular, quantidade);
          break;
        case 5:
          System.out.println("Qual o nome do Tablet você quer? ");
          nomeproduto = scanner.nextLine();
          Tablet tablet = new Tablet(nomeproduto);
          System.out.println("Qual a quantidade: ");
          quantidade = scanner.nextInt();
          carrinho.adicionarProduto(tablet, quantidade);
          break;
        case 6:
          System.out.println("Voltando...");
          break;
        default:
          System.out.println("Opção inválida, tente novamente");
      }
    } while (opcao != 6);
  }
}
