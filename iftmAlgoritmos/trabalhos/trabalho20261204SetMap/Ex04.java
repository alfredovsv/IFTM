import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Ex04{
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        Set<String> lista = new HashSet<>();
        String nome = "";
        
        do{
            nome = s.nextLine();
            if (!nome.equalsIgnoreCase("Fim"))
                lista.add(nome);
            
        } while (!nome.equalsIgnoreCase("Fim"));
        
        String busca = s.nextLine();
        
        if (lista.contains(busca))
            System.out.println("Existe");
        else
            System.out.println("Não Existe");
    }
}
