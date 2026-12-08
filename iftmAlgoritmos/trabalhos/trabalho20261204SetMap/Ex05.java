import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Ex05 {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        Set<String> lista = new HashSet<>();
        
        int op = 0;
        String nome;
        
        while (op != 7){
            System.out.println("----- SISTEMA LISTA DE CONVIDADOS -------");
            System.out.println("1 - Adicionar um convidado");
            System.out.println("2 - Remover um convidado");
            System.out.println("3 - Verificar se um conivdado está na lista");
            System.out.println("4 - Exibir todos os convidados");
            System.out.println("5 - Imprimir a quanitdade de convidados cadastrados");
            System.out.println("6 - Apagar todos os convidados");
            System.out.println("7 - Sair");
            System.out.println("\nDigite a opção");
            op = s.nextInt();
            s.nextLine(); //limpra buffer
            
            
            switch(op){
                case 1:
                    System.out.print("ADD - nome: ");
                    nome = s.nextLine();
                    lista.add(nome);
                    break;
                case 2:
                    System.out.print("REMOVER - nome: ");
                    nome = s.nextLine();
                    lista.remove(nome);
                    break;
                case 3:
                    System.out.print("BUSCA - nome: ");
                    nome = s.nextLine();
                    if (lista.contains(nome))
                        System.out.println("Nome EXISTE na lista");
                    else
                        System.out.println("Nome NÃO existe na lista");
                    break;
                case 4:
                    for (String nm : lista)
                        System.out.println(nm);
                    break;
                case 5:
                    System.out.println(lista.size());
                    break;
                case 6:
                    lista.clear();
                    System.out.println("Lista excluída");
                    break;
                case 7:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
            
            
        }
    }
}