import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        ArrayList<Integer> listaEntradas = new ArrayList<>();
        Integer fim = s.nextInt();
        Integer soma = 0;
        Integer maior = 0;
        ArrayList<Integer> listaPares = new ArrayList<>();
        
        
        for (int i = 1 ; i <= fim; i++)
            listaEntradas.add(s.nextInt());
        
        System.out.print("Lista:");
        for (Integer n : listaEntradas){
            System.out.print(" " + n);
            soma +=n;
            
            if (n > maior)
                maior = n;
                
            if ((n % 2) == 0 )
                listaPares.add(n);
        }
        
        System.out.print("\nSoma: " + soma);
        System.out.print("\nMaior: " + maior);
        
        System.out.print("\nLista após remover ímpares:");
        for (Integer n : listaPares)
            System.out.print(" " + n);
        
        s.close();
    }
    
    // outros métodos, se necessário
}