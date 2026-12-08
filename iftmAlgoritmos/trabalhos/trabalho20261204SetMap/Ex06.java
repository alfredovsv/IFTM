import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Ex06 {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        Map<Integer , Integer> listaNum = new HashMap<>();
        Integer num = s.nextInt();
        s.nextLine(); //limpar buffer
        
    
        Integer cont = 0;
        
        while(num >=0){
            
            //if (listaNum.get(num))
            cont = listaNum.getOrDefault(num, 0) + 1;
            listaNum.put(num, cont);
            
            num = s.nextInt();
            s.nextLine(); //Limpa
        }
        
        for (Integer chave : listaNum.keySet())
            System.out.println(chave + ": " + listaNum.get(chave));
        
    }
}