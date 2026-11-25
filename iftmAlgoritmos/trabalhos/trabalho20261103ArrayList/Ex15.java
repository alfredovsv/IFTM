import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        ArrayList<Integer> numeros = new ArrayList<>();
        int n = s.nextInt();
        
        for (int i = 0; i < n; i++)
            numeros.add(s.nextInt());
        
        int busca = s.nextInt();
        
        int qte = Collections.frequency(numeros, busca);
        
        System.out.print("Lista:");
        for (Integer num : numeros)
            System.out.print(" " + num);
        
        System.out.println("\nOcorrências de " + busca + ": " + qte);
        
        
        
        s.close();
        
    }
    
    // outros métodos, se necessário
}