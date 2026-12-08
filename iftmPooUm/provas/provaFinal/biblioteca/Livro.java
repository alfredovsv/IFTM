package biblioteca;

public class Livro {

    private String isbn, titulo, autor;
    private int anoPublicacao;
    private int quantidadeDisponivel;

    // Construtor completo (com ano de publicação)
    public Livro(String i, String t, String a, int ano, int q) {
        isbn = i;
        titulo = t;
        autor = a;
        anoPublicacao = ano;
        quantidadeDisponivel = q;
    }

    // Construtor sobrecarregado: livro SEM ano (no relatório aparece "S/D")
    public Livro(String i, String t, String a, int q) {
        isbn = i;
        titulo = t;
        autor = a;
        anoPublicacao = 0;                        
        quantidadeDisponivel = q;
    }

    public void emprestarExemplar() {
        quantidadeDisponivel--;                   // um exemplar a menos na estante
    }

    public void devolverExemplar() {
        quantidadeDisponivel++;                   // o exemplar voltou
    }

    // getters necessários: busca, consulta e relatório de livros
    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    // Texto do ano: o número ou "S/D" (sem data)
    public String getAnoTexto() {
        if (anoPublicacao == 0) {
            return "S/D";
        }
        return "" + anoPublicacao;
    }
}
