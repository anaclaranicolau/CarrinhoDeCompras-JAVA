public class Main {
    public static void main(String[] args) {
        EstoqueProdutos estoque = new EstoqueProdutos();
        estoque.adicionaProduto(new ProdutoEstoque("monitor", 500, 100));
        estoque.adicionaProduto(new ProdutoEstoque("telefone", 150, 300));
        estoque.adicionaProduto(new ProdutoEstoque("teclado", 70, 50));
        estoque.adicionaProduto(new ProdutoEstoque("mouse", 50, 50));
        estoque.adicionaProduto(new ProdutoEstoque("computador", 1500, 2));

        CarrinhoCompra carrinho = new CarrinhoCompra(estoque);
        carrinho.adicionaItem(new Item("monitor", 2));
        carrinho.adicionaItem(new Item("telefone", 5));
        carrinho.adicionaItem(new Item("teclado", 2));
        carrinho.adicionaItem(new Item("mouse", 1));
        carrinho.adicionaItem(new Item("computador",1));

        carrinho.verificaEstoque();
        System.out.println("A soma dos produtos do carrinho é: " + carrinho.calculaTotal());

        MeuOrcamento orcamento = new MeuOrcamento();
        orcamento.setValor(5000);

        System.out.println("O total do carrinho deu " + carrinho.calculaTotal());
        

        if (orcamento.podeComprar(carrinho)) {
            System.out.println("Pode comprar");
            orcamento.verificaOrcamento(carrinho);
            System.out.println("Compra finalizada! Novo saldo: " + orcamento.getValor());
        } else {
            System.out.println("Orçamento ou estoque insuficiente :(");
        }


    }
}