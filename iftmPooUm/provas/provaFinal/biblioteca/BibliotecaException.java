package biblioteca;

// Exceção própria do sistema. No diagrama o construtor aparece como
// "BbliotecaException" (erro de digitação): o construtor PRECISA ter
// exatamente o nome da classe, então o correto é BibliotecaException.
public class BibliotecaException extends Exception {

    public BibliotecaException(String mensagem) {
        super(mensagem);                          // guarda a mensagem (lida com getMessage())
    }
}
