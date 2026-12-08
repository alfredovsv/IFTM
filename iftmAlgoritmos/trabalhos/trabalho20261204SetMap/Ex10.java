import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.Objects;

public class Ex10{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        Map<String, Aluno> matriculados = new HashMap<>();
        Map<String, Double> notas = new HashMap<>();
        Integer op = 0;
        String matricula;
        
        
        while(op != 5){
            System.out.println("1 - Adicionar um aluno");
            System.out.println("2 - Adicionar uma nota a um aluno");
            System.out.println("3 - Calcular as média das notas de todos os alunos");
            System.out.println("4 - Imprimir os dados dos alunos");
            System.out.println("5 - Encerrar o programa");
            
            System.out.print("\nDigite opção: ");
            op = s.nextInt();
            s.nextLine(); //limpa
            
            switch (op){
                case 1:
                    System.out.print("Matricula: ");
                    matricula = s.nextLine();
                    System.out.print("Nome: ");
                    String nome = s.nextLine();
                    System.out.print("CPF: ");
                    String cpf = s.nextLine();
                    
                    Aluno aluno = new Aluno(matricula, nome, cpf);
                    matriculados.put(matricula, aluno);
                    
                    System.out.println("Adicionado com sucesso.");
                    s.nextLine();
                    
                    break;
                case 2: 
                    System.out.print("Matricula: ");
                    matricula = s.nextLine();
                    System.out.print("Nota: " );
                    Double nota = s.nextDouble();
                    
                    notas.put(matricula, nota);
                    
                    System.out.println("Nota adiciona do com sucesso.");
                    s.nextLine();
                    
                    break;
                case 3:
                    if (notas.isEmpty()){
                       System.out.println("Não há notas cadastradas.");
                    }else {
                        Double soma = 0.0;
                        for (Double n : notas.values())
                            soma += n;
                        Double media = notas.isEmpty() ? 0.0 : soma / notas.size();
                        System.out.printf("Média = %.2f", media);
                    }
                    s.nextLine();
                   break;
                case 4:
                    for (String mat : matriculados.keySet()){
                        System.out.println("-------");
                        System.out.println("Matricula: " + matriculados.get(mat).getMatricula());
                        System.out.println("Nome: " + matriculados.get(mat).getNome());
                        System.out.println("CPF: " + matriculados.get(mat).getCpf());
                        System.out.println("Nota: " + notas.get(mat));
                    }
                    s.nextLine();
                    break;
                case 5:
                    System.out.println("Saindo...");
                    s.nextLine();
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
            
        }
        
    }    

}

class Aluno{
    private String matricula;
    private String nome;
    private String cpf;
    
    public Aluno (String matricula, String nome, String cpf){
        this.nome = nome;
        this.matricula = matricula;
        this.cpf = cpf;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getMatricula(){
        return matricula;
    }
    public String getCpf(){
        return cpf;
    }
    
    @Override
    public boolean equals(Object o){
        if (this == o ) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return matricula.equals(((Aluno) o).getMatricula());
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(matricula);
    }
}