import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Ex02 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        // implemente a lógica da questão
        Set<String> palavras = new HashSet<>();
        
        String palavra = s.nextLine().toLowerCase();
        
        while (!palavra.equals("fim")){
            palavras.add(palavra);
            palavra = s.nextLine().toLowerCase();
        }
        
        String busca = s.nextLine().toLowerCase();
        
        System.out.println("Distintas: " + palavras.size());
        
        if (palavras.contains(busca))
            System.out.println("Encontrada");
        else
            System.out.println("Não encontrada");
        
        s.close();

    }
    // outros métodos, se necessário
}
