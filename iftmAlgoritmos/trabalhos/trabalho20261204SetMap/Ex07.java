import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Ex07{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        
        Map<String, Integer> lista = new HashMap<>();
        
        String ent = s.nextLine();
        
        while(!ent.equalsIgnoreCase("Fim")){
            String[] arrEnt = ent.split(" ");
            lista.put(arrEnt[0], Integer.parseInt(arrEnt[1]));
            
            ent = s.nextLine();
            
        }
        
        //Invertendo a lista
        Map <Integer, String> listaInvertida = new HashMap<>();
        
        for (String k : lista.keySet())
            listaInvertida.put(lista.get(k), k);
        
        System.out.println(listaInvertida);
    }
}