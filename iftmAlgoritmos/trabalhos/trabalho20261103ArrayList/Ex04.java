import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        ArrayList<String> listaConvidados = new ArrayList<>();
        String nome = "";
        while(!nome.equalsIgnoreCase("fim")){
            nome = s.nextLine();
            
            if(!nome.equalsIgnoreCase("fim")){
                if (!verificaSeNomeCadastrado(listaConvidados,nome)){
                    listaConvidados.add(nome);
                }else {
                    System.out.println("convidado existe");
                }
            }
        }
        
        if (listaConvidados.isEmpty())
            System.out.println("Lista vazia");
        else{
            System.out.println(String.join("-",listaConvidados));
        }
        
        String pesquisa = s.nextLine();
        if(listaConvidados.contains(pesquisa))
            System.out.println("Lista encontrado: " + pesquisa);
        else
            System.out.println("Não existe convidado chamado " + pesquisa);
        s.close();
    }
    
    // outros métodos, se necessário
    public static boolean verificaSeNomeCadastrado(ArrayList<String> listaConvidados, String nome){
        for (String convidado : listaConvidados)
            if (convidado.equalsIgnoreCase(nome))
                return true;
        return false;
    }
    

}