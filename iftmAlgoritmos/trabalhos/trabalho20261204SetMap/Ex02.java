import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class Ex02 {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        Set<Integer> lista1 = new HashSet<>();
        Set<Integer> lista2 = new HashSet<>();
        Integer op1 = 0;
        Integer op2 = 0;
        
        while (op1 >= 0){
            op1 = s.nextInt();
            s.nextLine(); //Limpa bufffer
            if (op1 >= 0)
                lista1.add(op1);
        }
        
        while (op2 >= 0){
            op2 = s.nextInt();
            s.nextLine(); //limpa buffer
            if (op2 >= 0)
                lista2.add(op2);
            
        }
        
        //Set<Integer> comuns = new HashSet<>();
            
        for (Integer num : lista1){
            if (lista2.contains(num))
                System.out.print(num + " ");
            
        }
        
        s.close();
        
        
    }
}