public class MeuOrcamento {
    private double valor;

    public void setValor(double valor) {
        if (valor < 0) {
            System.out.println("Aviso: Orçamento não pode ser negativo, setando como 0...");
            this.valor = 0;
        } else {
            this.valor = valor;
        }
    }
    public double getValor() { //retornar atual
        return this.valor;
    }

    public boolean podeComprar(CarrinhoCompra carrinho) {
        return this.valor >= carrinho.calculaTotal();
    }

    public void verificaOrcamento(CarrinhoCompra carrinho) { //validar e processar a compra
        if (!podeComprar(carrinho)) {
            System.out.println("Não tem dinheiro suficiente,volte mais rico...");
            return;
        }
        if (carrinho.verificaEstoque()) {
            this.valor -= carrinho.calculaTotal();
            System.out.println("Compra finalizada");
        } else {
            System.out.println("Erro");
        }
    }
}