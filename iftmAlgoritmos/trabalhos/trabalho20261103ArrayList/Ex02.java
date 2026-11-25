import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        ArrayList<String> listaEntrada = new ArrayList<>();
        String entrada = "";
        
        while(!entrada.equalsIgnoreCase("FIM")){
            entrada = s.nextLine();
            if (!entrada.equalsIgnoreCase("FIM"))
                listaEntrada.add(entrada);
        }
        
        for (int i = listaEntrada.size()-1; i >= 0; i-- )
            System.out.println(listaEntrada.get(i));
        
        
        s.close();
    }
    
    // outros métodos, se necessário
}