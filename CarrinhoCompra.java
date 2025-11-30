import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompra {
    private EstoqueProdutos estoque; //recebe um objeto do tipo
    private List<Item> itens; //produtos pro carrinho

    public CarrinhoCompra(EstoqueProdutos estoque) {
        this.estoque = estoque;
        this.itens = new ArrayList<>(); //inicializa lista vazia
    }

    public void adicionaItem(Item item) {
        itens.add(item);
    }

    public float calculaTotal() {
        float total = 0;
        for (Item item : itens) { //percorre
            ProdutoEstoque produto = estoque.buscaProduto(item.getNomeProduto());
            if (produto != null) { //produto encontrado?
                total += produto.getValor() * item.getQuantidade();
            }
        }
        return total;
    }
    public boolean verificaEstoque() { 
        for (Item item : itens) {
            ProdutoEstoque produto = estoque.buscaProduto(item.getNomeProduto());
            if (produto == null || produto.getQuantidade() < item.getQuantidade()) {
                System.out.println("Nao tem estoque");
                return false; // Não tem estoque suficiente
            }
        }
        
        // Se chegou aqui, tem estoque para tudo
        for (Item item : itens) {
            ProdutoEstoque produto = estoque.buscaProduto(item.getNomeProduto());
            produto.setQuantidade(produto.getQuantidade() - item.getQuantidade()); //atualiza o estoque
        }
        
        return true;
    }
}