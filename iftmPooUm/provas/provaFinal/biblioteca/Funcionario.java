package biblioteca;

public class Funcionario {

    private String matricula, nome, senha;

    public Funcionario(String m, String n, String s) {
        matricula = m;
        nome = n;
        senha = s;
    }

    
    public boolean autenticar(String s) {
        return senha.equals(s);
    }

    // getters necessários: a Biblioteca procura pela matrícula e o App mostra o nome
    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }
}
