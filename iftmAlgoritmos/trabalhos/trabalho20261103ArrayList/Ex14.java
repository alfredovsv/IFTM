import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Ex14
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        ArrayList<Integer> lista1 = new ArrayList();
        ArrayList<Integer> lista2 = new ArrayList();
        
        // implemente a lógica do exercício
        int n = s.nextInt();
        
        for (int i = 0; i < n ; i++)
            lista1.add(s.nextInt());
        
        int m = s.nextInt();
        
        for (int i = 0; i < m; i++)
            lista2.add(s.nextInt());
            
        lista1.addAll(lista2);
        
        Collections.sort(lista1);
        
        System.out.print("Lista intercalada:");
        
        for (Integer l : lista1)
            System.out.print(" " + l);
        
        s.close();
    }
    
    // outros métodos, se necessário
}