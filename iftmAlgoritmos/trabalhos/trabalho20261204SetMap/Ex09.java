import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Ex09{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        
        String frase = s.nextLine();
        
        String[] letras = frase.split("");
        
        Map <String, Integer> contagem = new HashMap<>();
        for (String letra : letras){
            if (!letra.equals(" ")){
                Integer cont = contagem.getOrDefault(letra, 0) + 1;
                contagem.put(letra, cont);
            }
        }
        
        System.out.println(contagem);
        
        
    }
} 