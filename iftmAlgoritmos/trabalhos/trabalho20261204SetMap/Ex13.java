import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Ex13{
    public static void main (String[] args){
       Scanner s = new Scanner(System.in);
        HashMap<String, Integer> votos = new HashMap<>();
        String atividade = s.nextLine();
        while (!atividade.equals("fim")) {
            votos.put(atividade, votos.getOrDefault(atividade, 0) + 1);
            atividade = s.nextLine();
        }
        s.close(); 
        
        for (String v : votos.keySet())
            System.out.println(v + ": " + votos.get(v));
    }
    
}