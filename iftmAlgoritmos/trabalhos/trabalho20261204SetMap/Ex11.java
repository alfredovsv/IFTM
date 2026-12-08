import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Ex11 {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        Set<String> visitantes = new HashSet<>();
        String vis = s.nextLine();
        
        while (!vis.equalsIgnoreCase("Fim")){
           
            visitantes.add(vis);
            
            vis = s.nextLine();
        }
        
        s.close();
        
        System.out.print("visitantes:");
        for (String v : visitantes){
            System.out.print(" " + v);
        }
        System.out.println("\nQuantidade: " + visitantes.size());
    }
}