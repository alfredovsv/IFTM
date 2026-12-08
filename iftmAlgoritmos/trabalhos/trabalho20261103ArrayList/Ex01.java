import java.util.Scanner;
import java.util.ArrayList;

public class Ex01
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        ArrayList<Integer> entradas = new ArrayList<>();
        Integer num = 0;
        Integer soma = 0;
        
        while(num >= 0){
            num =  s.nextInt();
            if(num >=0)
                entradas.add(num);
        }
        
        s.close();
        
        System.out.println(entradas.size());
        
        for (Integer e : entradas)
            soma += e;
            
        System.out.print("soma = " + soma);
    }
    
    // outros métodos, se necessário
}