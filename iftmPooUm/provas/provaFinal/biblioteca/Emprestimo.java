package biblioteca;

import java.time.LocalDate;

public class Emprestimo {

    private int id;
    private Aluno aluno;
    private Livro livro;
    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;              
    private boolean usoLocal;
    private Multa multa;                          
    private static int totalEmprestimos = 0;      

    
    public Emprestimo(Aluno a, Livro l, boolean local, int prazoDias) {
        totalEmprestimos++;
        id = totalEmprestimos;                    
        aluno = a;
        livro = l;
        usoLocal = local;
        dataRetirada = LocalDate.now();
        if (usoLocal) {
            dataPrevistaDevolucao = dataRetirada;               
        } else {
            dataPrevistaDevolucao = dataRetirada.plusDays(prazoDias);
        }
        dataDevolucao = null;
        multa = null;
        livro.emprestarExemplar();                
    }

    public void registrarDevolucao(LocalDate data) {
        dataDevolucao = data;
        livro.devolverExemplar();                 
        if (!usoLocal) {                          
            long dias = BibliotecaUtil.calcularDiasAtraso(dataPrevistaDevolucao, data);
            if (dias > 0) {
                multa = new Multa(dias);         
            }
        }
    }

    
    public boolean isAtivo() {
        return dataDevolucao == null;
    }

       public boolean isAtrasado() {
        return !usoLocal && isAtivo() && LocalDate.now().isAfter(dataPrevistaDevolucao);
    }

    public boolean temMultaPendente() {
        return multa != null && !multa.isPaga();
    }

    // getters necessários: Biblioteca e App precisam desses dados
    public int getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public Multa getMulta() {
        return multa;
    }

    public boolean isUsoLocal() {
        return usoLocal;
    }

    public static int getTotalEmprestimos() {
        return totalEmprestimos;
    }
}
