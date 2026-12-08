package biblioteca;

import java.util.List;
import java.util.Scanner;

public class App {

    // acessoBiblioteca() e acessoAluno() não têm parâmetros no diagrama, então a
    // biblioteca e o Scanner precisam ser compartilhados como atributos static
    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== BIBLIOTECA ESCOLAR =====");
            System.out.println("1 - Modo Biblioteca (funcionário)");
            System.out.println("2 - Modo Aluno");
            System.out.println("0 - Sair");
            opcao = lerOpcao();
            if (opcao == 1) {
                acessoBiblioteca();
            } else if (opcao == 2) {
                acessoAluno();
            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }
        }
        System.out.println("Sistema encerrado.");
        s.close();
    }

    public static void acessoBiblioteca() {
        System.out.print("Matrícula do funcionário: ");
        String matricula = s.nextLine();
        System.out.print("Senha: ");
        String senha = s.nextLine();
        Funcionario f = biblioteca.autenticarFuncionario(matricula, senha);
        if (f == null) {
            System.out.println("Acesso negado: somente funcionários cadastrados.");
            return;
        }
        System.out.println("Bem-vindo(a), " + f.getNome() + "!");

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MODO BIBLIOTECA ---");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Realizar empréstimo");
            System.out.println("3 - Registrar devolução");
            System.out.println("4 - Relatório de livros");
            System.out.println("5 - Relatório de alunos devedores");
            System.out.println("6 - Relatório de usuários no mês");
            System.out.println("0 - Voltar");
            opcao = lerOpcao();
            try {
                if (opcao == 1) {
                    cadastrarLivro();
                } else if (opcao == 2) {
                    realizarEmprestimo();
                } else if (opcao == 3) {
                    registrarDevolucao();
                } else if (opcao == 4) {
                    relatorioLivros();
                } else if (opcao == 5) {
                    relatorioDevedores();
                } else if (opcao == 6) {
                    relatorioUsuariosMes();
                } else if (opcao != 0) {
                    System.out.println("Opção inválida.");
                }
            } catch (BibliotecaException e) {     // erros de regra de negócio
                System.out.println("Atenção: " + e.getMessage());
            }
        }
    }

    public static void acessoAluno() {
        System.out.print("Matrícula do aluno: ");
        String matricula = s.nextLine();
        Aluno aluno = biblioteca.autenticarAluno(matricula);
        if (aluno == null) {
            System.out.println("Acesso negado: somente alunos matriculados na escola.");
            return;
        }
        System.out.println("Olá, " + aluno.getNome() + "!");

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MODO ALUNO ---");
            System.out.println("1 - Consultar acervo");
            System.out.println("2 - Meus empréstimos e multas");
            System.out.println("3 - Pagar multa");
            System.out.println("0 - Voltar");
            opcao = lerOpcao();
            if (opcao == 1) {
                consultarAcervo();
            } else if (opcao == 2) {
                meusEmprestimos(aluno);
            } else if (opcao == 3) {
                pagarMulta(aluno);
            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }
        }
    }

    // ---------- operações do modo biblioteca ----------

    private static void cadastrarLivro() throws BibliotecaException {
        System.out.print("ISBN: ");
        String isbn = s.nextLine();
        System.out.print("Título: ");
        String titulo = s.nextLine();
        System.out.print("Autor: ");
        String autor = s.nextLine();
        if (!BibliotecaUtil.validarTexto(isbn) || !BibliotecaUtil.validarTexto(titulo)
                || !BibliotecaUtil.validarTexto(autor)) {
            throw new BibliotecaException("ISBN, título e autor são obrigatórios.");
        }
        System.out.print("Ano de publicação (0 se não souber): ");
        int ano = lerNumero();
        System.out.print("Quantidade de exemplares: ");
        int quantidade = lerNumero();
        if (quantidade <= 0) {
            throw new BibliotecaException("A quantidade deve ser maior que zero.");
        }
        Livro livro;
        if (ano > 0) {
            livro = new Livro(isbn, titulo, autor, ano, quantidade);   // construtor com ano
        } else {
            livro = new Livro(isbn, titulo, autor, quantidade);        // construtor sem ano
        }
        biblioteca.cadastrarLivro(livro);
        System.out.println("Livro cadastrado.");
    }

    private static void realizarEmprestimo() throws BibliotecaException {
        System.out.print("Matrícula do aluno: ");
        String matricula = s.nextLine();
        System.out.print("ISBN do livro: ");
        String isbn = s.nextLine();
        System.out.print("Tipo (L = local / D = domiciliar): ");
        String tipo = s.nextLine();
        Emprestimo e;
        if (tipo.equalsIgnoreCase("L")) {
            e = biblioteca.realizarEmprestimo(matricula, isbn, true);
        } else {
            e = biblioteca.realizarEmprestimo(matricula, isbn, false);   // prazo padrão de 7 dias
        }
        System.out.println("Empréstimo nº " + e.getId() + " realizado. Devolução prevista: "
                + BibliotecaUtil.formatarData(e.getDataPrevistaDevolucao()));
    }

    private static void registrarDevolucao() throws BibliotecaException {
        System.out.print("Número do empréstimo: ");
        int id = lerNumero();
        Emprestimo e = biblioteca.devolverLivro(id);
        System.out.println("Devolução registrada: " + e.getLivro().getTitulo());
        if (e.temMultaPendente()) {
            System.out.printf("Devolvido com atraso. Multa: R$ %.2f%n", e.getMulta().getValor());
        }
    }

    private static void relatorioLivros() {
        System.out.println("--- RELATÓRIO DE LIVROS (Total Empréstimos Históricos: "
                + Emprestimo.getTotalEmprestimos() + ") ---");
        for (Livro l : biblioteca.getAcervo()) {
            System.out.println("[" + l.getIsbn() + "] " + l.getTitulo() + " - " + l.getAutor()
                    + " (" + l.getAnoTexto() + ") | Disp: " + l.getQuantidadeDisponivel());
        }
    }

    private static void relatorioDevedores() {
        System.out.println("--- ALUNOS DEVEDORES / COM MULTA ---");
        imprimirAlunos(biblioteca.gerarRelatorioDevedores());
    }

    private static void relatorioUsuariosMes() {
        System.out.println("--- USUÁRIOS NO MÊS CORRENTE ---");
        imprimirAlunos(biblioteca.gerarRelatoriosUsuariosNomes());
    }

    private static void imprimirAlunos(List<Aluno> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum aluno.");
        }
        for (Aluno a : lista) {
            System.out.println(a.getNome() + " (Mat: " + a.getMatricula() + " - Turma: " + a.getTurma() + ")");
        }
    }

    

    private static void consultarAcervo() {
        System.out.print("Título ou autor: ");
        String termo = s.nextLine().toLowerCase();
        int encontrados = 0;
        for (Livro l : biblioteca.getAcervo()) {
            if (l.getTitulo().toLowerCase().contains(termo) || l.getAutor().toLowerCase().contains(termo)) {
                String situacao = "Disponível (" + l.getQuantidadeDisponivel() + ")";
                if (l.getQuantidadeDisponivel() == 0) {
                    situacao = "Indisponível";
                }
                System.out.println("[" + l.getIsbn() + "] " + l.getTitulo() + " - " + l.getAutor() + " | " + situacao);
                encontrados++;
            }
        }
        if (encontrados == 0) {
            System.out.println("Nenhum livro encontrado.");
        }
    }

    private static void meusEmprestimos(Aluno aluno) {
        int total = 0;
        for (Emprestimo e : biblioteca.getEmprestimos()) {
            if (e.getAluno() == aluno) {
                if (e.isAtivo()) {
                    String tipo = e.isUsoLocal() ? "local" : "domiciliar";
                    String atraso = e.isAtrasado() ? " (ATRASADO)" : "";
                    System.out.println("Nº " + e.getId() + " - " + e.getLivro().getTitulo() + " (" + tipo
                            + ") - devolver até " + BibliotecaUtil.formatarData(e.getDataPrevistaDevolucao()) + atraso);
                    total++;
                }
                if (e.temMultaPendente()) {
                    System.out.printf("Multa pendente (%s): R$ %.2f%n", e.getLivro().getTitulo(), e.getMulta().getValor());
                    total++;
                }
            }
        }
        if (total == 0) {
            System.out.println("Nenhum livro em sua posse e nenhuma multa pendente.");
        }
    }

    private static void pagarMulta(Aluno aluno) {
        double total = 0;
        for (Emprestimo e : biblioteca.getEmprestimos()) {
            if (e.getAluno() == aluno && e.temMultaPendente()) {
                total = total + e.getMulta().getValor();
            }
        }
        if (total == 0) {
            System.out.println("Você não possui multas pendentes.");
        } else {
            biblioteca.pagarMultasAluno(aluno);
            System.out.printf("Multas pagas: R$ %.2f. Cadastro liberado para novos empréstimos.%n", total);
        }
    }

    

    private static int lerOpcao() {
        System.out.print("Opção: ");
        return lerNumero();
    }

    private static int lerNumero() {
        try {
            return Integer.parseInt(s.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;                            
        }
    }
}
