package biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Funcionario> funcionarios;       // no diagrama: List<Funcionarios> (classe não existe)
    private List<Aluno> alunos;
    private List<Livro> acervo;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        funcionarios = new ArrayList<>();
        alunos = new ArrayList<>();
        acervo = new ArrayList<>();
        emprestimos = new ArrayList<>();

        // Composição: os funcionários são criados DENTRO da biblioteca
        funcionarios.add(new Funcionario("F01", "Ana Costa", "1234"));
        funcionarios.add(new Funcionario("F02", "Carlos Lima", "abcd"));

        // Alunos matriculados (não há método para cadastrar aluno no diagrama)
        alunos.add(new Aluno("A01", "Lucas Silva", "3º Ano A"));
        alunos.add(new Aluno("A02", "Maria Oliveira", "2º Ano B"));
        alunos.add(new Aluno("A03", "Pedro Souza", "1º Ano C"));

        // Acervo inicial (os dois últimos sem ano -> "S/D")
        acervo.add(new Livro("101", "Dom Casmurro", "Machado de Assis", 1899, 2));
        acervo.add(new Livro("102", "O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943, 2));
        acervo.add(new Livro("103", "Clean Code", "Robert C. Martin", 2008, 1));
        acervo.add(new Livro("104", "1984", "George Orwell", 4));
        acervo.add(new Livro("105", "A Revolução dos Bichos", "George Orwell", 2));

        
        emprestimos.add(new Emprestimo(alunos.get(0), acervo.get(2), false, 7));
       
        Emprestimo e = new Emprestimo(alunos.get(2), acervo.get(1), false, 7);
        e.registrarDevolucao(LocalDate.now().plusDays(10));
        emprestimos.add(e);
    }

    public Funcionario autenticarFuncionario(String matricula, String senha) {
        for (Funcionario f : funcionarios) {
            if (f.getMatricula().equalsIgnoreCase(matricula) && f.autenticar(senha)) {
                return f;
            }
        }
        return null;                              
    }

    public Aluno autenticarAluno(String matricula) {
        for (Aluno a : alunos) {
            if (a.getMatricula().equalsIgnoreCase(matricula)) {
                return a;
            }
        }
        return null;                              
    }

    public void cadastrarLivro(Livro livro) throws BibliotecaException {
        if (buscarLivroPorISBN(livro.getIsbn()) != null) {
            throw new BibliotecaException("Já existe um livro com o ISBN " + livro.getIsbn() + ".");
        }
        acervo.add(livro);
    }

    public Livro buscarLivroPorISBN(String isbn) {
        for (Livro l : acervo) {
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }

    // Pendência = livro atrasado OU multa não paga
    public Boolean alunoPossuiPendencias(Aluno aluno) {
        for (Emprestimo e : emprestimos) {
            if (e.getAluno() == aluno && (e.isAtrasado() || e.temMultaPendente())) {
                return true;
            }
        }
        return false;
    }

    
    public Emprestimo realizarEmprestimo(String matricula, String isbn, Boolean usoLocal)
            throws BibliotecaException {
        return realizarEmprestimo(matricula, isbn, usoLocal, 7);
    }

    
    public Emprestimo realizarEmprestimo(String matricula, String isbn, Boolean usoLocal, int prazoDias)
            throws BibliotecaException {
        Aluno aluno = autenticarAluno(matricula);
        if (aluno == null) {
            throw new BibliotecaException("Aluno não encontrado.");
        }
        Livro livro = buscarLivroPorISBN(isbn);
        if (livro == null) {
            throw new BibliotecaException("Livro não encontrado.");
        }
        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new BibliotecaException("Não há exemplares disponíveis deste livro.");
        }
        if (alunoPossuiPendencias(aluno)) {
            throw new BibliotecaException("Empréstimo bloqueado: o aluno possui livro atrasado ou multa em aberto.");
        }
        Emprestimo e = new Emprestimo(aluno, livro, usoLocal, prazoDias);   // composição: criado aqui dentro
        emprestimos.add(e);
        return e;
    }

    
    public Emprestimo devolverLivro(int id) throws BibliotecaException {
        for (Emprestimo e : emprestimos) {
            if (e.getId() == id) {
                if (!e.isAtivo()) {
                    throw new BibliotecaException("Este empréstimo já foi devolvido.");
                }
                e.registrarDevolucao(LocalDate.now());
                return e;
            }
        }
        throw new BibliotecaException("Empréstimo " + id + " não encontrado.");
    }

    public void pagarMultasAluno(Aluno aluno) {
        for (Emprestimo e : emprestimos) {
            if (e.getAluno() == aluno && e.temMultaPendente()) {
                e.getMulta().pagar();
            }
        }
    }

    // No diagrama: List>Aluno> (erro de digitação) -> List<Aluno>
    public List<Aluno> gerarRelatorioDevedores() {
        List<Aluno> devedores = new ArrayList<>();
        for (Aluno a : alunos) {
            if (alunoPossuiPendencias(a)) {
                devedores.add(a);
            }
        }
        return devedores;
    }

    
    public List<Aluno> gerarRelatoriosUsuariosNomes() {
        List<Aluno> usuarios = new ArrayList<>();
        LocalDate hoje = LocalDate.now();
        for (Emprestimo e : emprestimos) {
            LocalDate d = e.getDataRetirada();
            if (d.getMonthValue() == hoje.getMonthValue() && d.getYear() == hoje.getYear()
                    && !usuarios.contains(e.getAluno())) {
                usuarios.add(e.getAluno());
            }
        }
        return usuarios;
    }

    // getters necessários (o diagrama não tem métodos para o relatório de livros,
    // a consulta por título/autor e "meus empréstimos"; o App usa estas listas)
    public List<Livro> getAcervo() {
        return acervo;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
}
