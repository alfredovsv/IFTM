package trabalhos.Lista05ExeSala;

public class Produto {
private String nome;
    private int quantidadeEstoque;
    private double precoUnitario;
    private boolean promocao;
    private static int totalProdutosCadastrados;

    public Produto(String nome, int quantidadeEstoque, double precoUnitario) {
        this.nome = nome;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precoUnitario = precoUnitario;
        totalProdutosCadastrados++;
    }

   
    public void setQuantidadeEstoque(int quantidadeEstoqueAbatimento) {
        // - O método setQuantidadeEstoque só deve aceitar valores maiores ou iguais a zero.
        // Clarimundo utilizei IllegalArgumentException, para ser mais especifico e não utilizar o trows, e vi que utilizou hoje também
        if (quantidadeEstoqueAbatimento < 0)
            throw new IllegalArgumentException("A quantidade tem que ser maior ou igual a zero. Não pode ser negativo! ");
        this.quantidadeEstoque -= quantidadeEstoqueAbatimento;
    }

    public void setPrecoUnitario(double precoUnitario) {
        // - O método setPrecoUnitario só deve aceitar valores estritamente maiores que zero.
        if (precoUnitario <= 0)
            throw new IllegalArgumentException("o Valor do produto tem que ser maior que zero.");
        this.precoUnitario = precoUnitario;
    }

    public void setPromocao(boolean promocao) { this.promocao = promocao; }
    public boolean isPromocao() { return promocao; }
    public String getNome() { return nome; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public double getPrecoUnitario() { return precoUnitario; }

    public static int getTotalProdutosCadastrados() { return totalProdutosCadastrados; }
}
