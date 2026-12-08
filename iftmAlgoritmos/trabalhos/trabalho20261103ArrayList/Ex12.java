import java.util.Scanner;
import java.util.ArrayList;

public class Ex12
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        ArrayList<String> tarefas = new ArrayList<>();
        String ent = "";
        
        do{
            ent = s.nextLine();
            if (!ent.equalsIgnoreCase("FIM"))
            tarefas.add(ent);
        }while(!ent.equalsIgnoreCase("FIM"));
        
        int n = s.nextInt();
        
        tarefas.subList(0,n).clear();
        
        System.out.println("Tarefas pendentes: " + String.join(" | ", tarefas));
        
        
        
        s.close();
    }
    
    // outros métodos, se necessário
}