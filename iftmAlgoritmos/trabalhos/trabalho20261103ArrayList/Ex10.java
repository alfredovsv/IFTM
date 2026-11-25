import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        ArrayList<Integer> lista = new ArrayList<>();
        //ArrayList<Integer> listaSemRepeticao = new ArrayList<>();
        
        // implemente a lógica do exercício
        int n = s.nextInt();
        s.nextLine(); //limpa
        
        
        
        for (int i = 0; i < n; i++){
            int num = s.nextInt();
            
            //valida se tem antes de adicionar
            if (!lista.contains(num))
                lista.add(num);
        }
        
        System.out.print("Lista sem repetidos:");
        
        for (Integer num : lista)
            System.out.print(" " + num);
        
        s.close();
    }
    
    // outros métodos, se necessário
}