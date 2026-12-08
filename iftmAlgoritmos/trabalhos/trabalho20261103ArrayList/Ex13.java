import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Ex13
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        int n = s.nextInt();
        s.nextLine(); //limpa
        
        ArrayList<String> lista = new ArrayList<>();
        
        for (int i = 0; i < n; i++)
            lista.add(s.nextLine());
        
        lista.sort(String.CASE_INSENSITIVE_ORDER);
        
        for (String l : lista)
            System.out.println(l);
        
        s.close();
    }
    
    // outros métodos, se necessário
}