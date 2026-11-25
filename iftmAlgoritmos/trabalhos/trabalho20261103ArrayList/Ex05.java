import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        ArrayList<String> lista_nome = new ArrayList<>();
        // implemente a lógica do exercício
        System.out.println("Digite Cinco números: ");
        
        for (int i = 1; i <=5 ; i++){
            lista_nome.add(s.nextLine());
        }
        
        System.out.println("Qual dos nomes abaixo você deseja excluir da lista?");
        imprimiLista(lista_nome);
        
        System.out.println("Informe o número correspondente ao nome a ser excluído: ");
        int excluir = s.nextInt();
        lista_nome.remove(excluir-1);
        
        imprimiLista(lista_nome);
        
        s.close();
    }
    
    public static void imprimiLista(ArrayList<String> lista_nome){
        int index= 1;
        for (String nome : lista_nome){
            System.out.println(index + ". " + nome);
            index++;
        }
    }
    
    // outros métodos, se necessário
}