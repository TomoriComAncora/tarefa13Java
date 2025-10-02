import com.tarefa.lojava.Produto;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
  private List<ItemCarrinho> itens = new ArrayList<>();

  public void adicionarProduto(Produto produto, int quantidade) {
    ItemCarrinho itemCarrinho = new ItemCarrinho(produto, quantidade);
    itens.add(itemCarrinho);
  }

  public double valorCompra() {
    double total = 0;
    for (ItemCarrinho item : itens) {
      total += item.getProduto().getValor() * item.getQuantidade();
    }
    return total;
  }

  public void mostrarItensEQuantidades() {
    if (itens.isEmpty()) {
      System.out.println("Carrinho vazio.");
      return;
    }

    System.out.println("Itens no carrinho:");
    for (ItemCarrinho item : itens) {
      System.out.println(
          "- " + item.getProduto().getNome() + " | Quantidade: " + item.getQuantidade());
    }
    System.out.println("Total da compra: " + valorCompra() + " R$");
    System.out.println("xxxxxxxxxxxxxxxxxxx");
  }
}
