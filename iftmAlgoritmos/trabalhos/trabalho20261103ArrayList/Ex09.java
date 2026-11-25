import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        int n = s.nextInt();
        s.nextLine(); //limpa buffer
        ArrayList<Integer> lista = new ArrayList<>();
        
        for (int i = 1; i<=n; i++){
            lista.add(s.nextInt());
        }
        
        int pos = lista.indexOf(s.nextInt());
        if(pos >=0)
            System.out.println("Encontrado na posição: " + (pos + 1));
        else
            System.out.println("Não foi encontrado.");
        s.close();
    }
    
    // outros métodos, se necessário
}