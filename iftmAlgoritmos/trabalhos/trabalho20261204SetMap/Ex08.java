import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Ex08{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        Map<String,String> listaProd = new HashMap<>();
        Integer op = 0;
        String nome;
        String id;
        
        while(op != 5){
            System.out.println("1 - Adicionar um produto");
            System.out.println("2 - Buscar um produto pelo id");
            System.out.println("3 - Remover um produto pelo id");
            System.out.println("4 - Listar para os produtos");
            
            System.out.print("\nDigite opção: ");
            op = s.nextInt();
            s.nextLine(); //limpa
            
            switch (op){
                case 1:
                    System.out.print("Nome:");
                    nome = s.nextLine();
                    System.out.print("Id: ");
                    id = s.nextLine();
                    listaProd.put(id,nome);
                    System.out.println("Adicionado com sucesso.");
                    s.nextLine();
                    
                    break;
                case 2: 
                    System.out.print("id: ");
                    id = s.nextLine();
                    System.out.println("Seu produto é : " + listaProd.get(id));
                    s.nextLine();
                    break;
                case 3:
                    System.out.print("id: ");
                    id = s.nextLine();
                    if (listaProd.remove(id) == id)
                        System.out.println("Removido com sucesso!");
                    else
                        System.out.println("ID não encontrado!");
                    s.nextLine();
                   break;
                case 4:
                    listaProd.clear();
                    System.out.println("Lista excluida com sucesso");
                    s.nextLine();
                    break;
                case 5:
                    System.out.println("Saindo...");
                    s.nextLine();
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
            
        }
        
    }    

}