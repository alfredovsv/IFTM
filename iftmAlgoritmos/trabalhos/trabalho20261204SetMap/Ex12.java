import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Ex12 {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        Set<String> biblioteca1 = new HashSet<>();
        String livro1 = s.nextLine();
        
        while (!livro1.equalsIgnoreCase("Fim")){
           
            biblioteca1.add(livro1);
            
            livro1 = s.nextLine();
        }
        
        Set<String> biblioteca2 = new HashSet<>();
        String livro2 = s.nextLine();
        
        while (!livro2.equalsIgnoreCase("Fim")){
           
            biblioteca2.add(livro2);
            
            livro2 = s.nextLine();
        }
        
        s.close();
        
        
        Set<String> comum = new HashSet<>();
        for (String l : biblioteca1){
            if (!biblioteca2.contains(l))
                comum.add(l);
           
        }
        
        if(comum.isEmpty())
            System.out.println("Nenhum");
        else
            System.out.println(String.join(" ", comum));
       
    }
}