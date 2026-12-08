package biblioteca;

public class Aluno {

    private String matricula, nome, turma;

    public Aluno(String m, String n, String t) {
        matricula = m;
        nome = n;
        turma = t;
    }

    // getters necessários: autenticação (matrícula) e relatórios (nome, turma)
    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getTurma() {
        return turma;
    }
}
