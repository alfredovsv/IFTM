package trabalhos.Lista05ExeSala;

public class Venda {
   private int quantidadeTotalVendida;
    private double valorTotalVenda;
    private static double totalVendasMes = 0;

    public Venda(int quantidadeTotalVendida) {
        this.quantidadeTotalVendida = quantidadeTotalVendida;
    }

    //Deve acionar a classe utilitária para verificar se há estoque disponível.
    public boolean processarVenda(Produto produto) {
        //- Se não houver estoque: retorne false indicando falta de estoque.
        //Verificando estoque, se não tiver vou lança a execption informando que não tem estoque suficiente
        if (!EstoqueUtil.temEstoqueDisponivel(produto.getQuantidadeEstoque(), quantidadeTotalVendida))
            throw new IllegalArgumentException("Venda Item: " + produto.getNome() + " NÃO PROCESSADA, Estoque insuficiente!");

        //- Precisa verificar se o produto está em promoção. Se estiver e se a quantidade comprada for maior ou igual a 3, então aplique um desconto de 10% sobre o valor total da venda.
        if (produto.isPromocao() && quantidadeTotalVendida >= 3){
            produto.setPrecoUnitario(produto.getPrecoUnitario() * 0.9);
        }


        //- Se houver estoque: Decrementa a quantidade física do produto, calcula o valor desta venda específica, atualiza o acumulador estático do faturamento mensal (totalVendasMes) e retorn true indicando o sucesso da operação.
        produto.setQuantidadeEstoque(quantidadeTotalVendida);
        valorTotalVenda = produto.getPrecoUnitario() * quantidadeTotalVendida;
        totalVendasMes += valorTotalVenda;

        // Venda realizada com sucesso!
        // Item: Notebook
        // Qtd: 2
        // Preço Unitário: R$ 3500,00
        // Promoção: NÃO
        // Total da Venda: R$ 7000,00

        System.out.println("Venda realizada com sucesso");
        System.out.println("Item: " + produto.getNome());
        System.out.println("Qtd: " + quantidadeTotalVendida);
        System.out.println("Preço Unitário: " + produto.getPrecoUnitario());
        System.out.println("Promoção: " + (produto.isPromocao() ? "SIM" : "NÃO"));
        System.out.println("Total da Venda: " + valorTotalVenda);

        return true;
    }

    public int getQuantidadeVendida() { return quantidadeTotalVendida; }
    public double getValorTotalVenda() { return valorTotalVenda; }
    public static double getTotalVendasMes() { return totalVendasMes; }
}
