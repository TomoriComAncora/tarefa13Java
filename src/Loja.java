import java.util.Scanner;

public class Loja {
  public static void main(String[] args) {
    int opcao = 0;
    Scanner scanner = new Scanner(System.in);
    Carrinho carrinho = new Carrinho();
    Catalogo catalogo = new Catalogo();

    System.out.println("Bem vindo a LoJava");
    do {
      System.out.println("1 - Ver catálogo");
      System.out.println("2 - Finalizar");
      System.out.println("3 - Sair");
      opcao = scanner.nextInt();
      scanner.nextLine();
      switch (opcao) {
        case 1:
          catalogo.mostrarCatalogo();
          System.out.println("Você deseja fazer algum pedido?");
          String pedido = scanner.nextLine();
          if (pedido.equalsIgnoreCase("sim")) {
            catalogo.adicionarProdutoAoCarrinho(carrinho);
          } else {
            return;
          }
          break;
        case 2:
          carrinho.mostrarItensEQuantidades();
          break;
        case 3:
          System.out.println("Saindo...");
          break;
        default:
          System.out.println("Opção inválida, tente novamente.");
      }
    } while (opcao != 3);
  }
}
