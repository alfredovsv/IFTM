import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;

public class Ex03 {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>(); 
        Integer num = 0;
        
        while (num >= 0){
            num = s.nextInt();
            if (num >= 0)
                lista.add(num);
        }
        
        Set<Integer> listaSet = new HashSet<Integer>(lista);
      
        lista.clear();
        lista.addAll(listaSet);
        
        for (Integer n : lista)
            System.out.print(n + " ");
    }
}
