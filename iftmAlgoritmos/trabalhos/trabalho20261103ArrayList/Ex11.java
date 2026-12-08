import java.util.Scanner;
import java.util.ArrayList;

public class Ex11
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        int n = s.nextInt();
        
        ArrayList<Integer> par = new ArrayList<>();
        ArrayList<Integer> impar = new ArrayList<>();
        
        for (int i = 0; i < n; i++){
            int num = s.nextInt();
            
            if((num % 2) == 0)
                par.add(num);
            else
                impar.add(num);
        }
        
        System.out.print("Pares:");
        for (Integer p : par)
            System.out.print(" " + p);
            
        System.out.print("\nÍmpares:");
        for (Integer i : impar)
            System.out.print(" " + i);
        
        s.close();
    }
    
    // outros métodos, se necessário
}