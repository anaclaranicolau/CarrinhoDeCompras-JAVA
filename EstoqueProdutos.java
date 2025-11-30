import java.util.ArrayList;
import java.util.List;

public class EstoqueProdutos {
    private List<ProdutoEstoque> produtos;

    public EstoqueProdutos() {
        this.produtos = new ArrayList<>();
    }

    public void adicionaProduto(ProdutoEstoque produto) {
        produtos.add(produto);
    }

    public ProdutoEstoque buscaProduto(String nome) {
        for (ProdutoEstoque produto : produtos) {
            if (produto.getNome().equals(nome)) {
                return produto;
            }
        }
        return null;
    }
}