import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Ex14{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        Map<String,Integer> listaProd = new HashMap<>();
        Integer op = 0;
        String nome;
        Integer estoque;
        
        while(op != 6){
            System.out.println("1 - Cadastrar um item e sua quantidade inicial");
            System.out.println("2 - Consultar a quantidade de um item pelo nome");
            System.out.println("3 - Atualizar a quantidade de um item já cadastrado");
            System.out.println("4 - Remover um item");
            System.out.println("5 - Listar todos os itens e suas quantidades");
            System.out.println("6 - Encerrar o programa");
            
            
            System.out.print("\nDigite opção: ");
            op = s.nextInt();
            s.nextLine(); //limpa
            
            switch (op){
                case 1:
                    System.out.print("Nome:");
                    nome = s.nextLine();
                    System.out.print("Estoque: ");
                    estoque = s.nextInt();
                    s.nextLine();
                    listaProd.put(nome,estoque);
                    System.out.println("Adicionado com sucesso.");
                    s.nextLine();
                    
                    break;
                case 2: 
                    System.out.print("Nome: ");
                    nome = s.nextLine();
                    System.out.println("O estoque do item : " + listaProd.get(nome));
                    s.nextLine();
                    break;
                case 3:
                    System.out.print("Nome:");
                    nome = s.nextLine();
                    System.out.print("Estoque: ");
                    estoque = s.nextInt();
                    s.nextLine();
                    listaProd.put(nome,estoque);
                    System.out.println("Atualizado com sucesso.");
                    s.nextLine();
                    
                    break;
                   
                case 4:
                    System.out.print("Nome: ");
                    nome = s.nextLine();
                    
                    if (listaProd.remove(nome) != null)
                        System.out.println("Removido com sucesso!");
                    else
                        System.out.println("ID não encontrado!");
                    s.nextLine();
                   break;
                case 5:
                    for (String chave : listaProd.keySet()){
                        System.out.println("Item: " + chave + " - Estoque: " + listaProd.get(chave));
                        
                    }
                    s.nextLine();   
                    break;
                case 6:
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