import java.util.Scanner;
import java.util.ArrayList;

public class Ex08
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        int n = s.nextInt();
        s.nextLine(); //Limpa buffer
        ArrayList<Integer> lista = new ArrayList<>();
        int soma = 0;
        String listaString = "";
        
        for (int i = 1; i <= n; i++){
            lista.add(s.nextInt());
            //s.nextLine(); //limpa buffer
            
            //já vou somando aqui
            soma += lista.get(i-1); 
            listaString += " " + lista.get(i-1);
            
        }
        
        double media = (double)soma / (double)n;
        System.out.println("Lista: " + listaString.trim());
        System.out.println("Soma: " + soma);
        
        System.out.printf("Média: %.2f", media);
        
        
        
        s.close();
    }
    
    // outros métodos, se necessário
}