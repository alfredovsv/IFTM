import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.Objects;

public class Ex01{
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        Set<Aluno> matriculados = new HashSet<>();
        
        String mat = s.nextLine();
        
        while (!mat.equals("0")){
            String nome = s.nextLine();
            matriculados.add(new Aluno(mat,nome));
            
            mat = s.nextLine();
        }
        
        s.close();
        
        System.out.println("Alunos:");
        for (Aluno m : matriculados){
            System.out.println(m.getNome());
        }
    }
}

class Aluno{
    private String matricula;
    private String nome;
    
    public Aluno (String matricula, String nome){
        this.nome = nome;
        this.matricula = matricula;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getMatricula(){
        return matricula;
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
