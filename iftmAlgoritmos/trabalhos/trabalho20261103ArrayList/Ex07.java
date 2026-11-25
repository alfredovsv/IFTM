import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        // implemente a lógica do exercício
        ArrayList<Cliente> listaCliente = new ArrayList<>();
        int op = 0;
        
        do{
            System.out.println("Menu: 1-Inserir, 2-Listar, 3-Buscar por CPF, 4-Remover por CPF, 5-Apagar lista, 6-Sair");
            op = s.nextInt();
            s.nextLine(); //limpa Buffer
            
            switch(op){
                case 1:
                    String nome = s.nextLine();
                    String cpf = s.nextLine();
                    int idade = s.nextInt();
                    listaCliente.add(new Cliente(nome, cpf, idade));
                    System.out.println("Cliente inserido.");
                    break;
                case 2:
                    if (listaCliente.isEmpty())
                        System.out.println("Lista vazia.");
                    else
                        for (Cliente l : listaCliente)
                            System.out.println("Nome: " + l.getNome() + " | CPF: " + l.getCpf() + " | Idade: " + l.getIdade());
                    break;
                case 3:
                    String buscaCpf = s.nextLine();
                    String retorno = "Cliente não encontrado.";
                    for (Cliente l : listaCliente){
                        if (l.getCpf().equals(buscaCpf)){
                            retorno = "Cliente encotrado: " + l.getNome();
                        }
                    }
                    System.out.println(retorno);
                    
                    
                    break;
                case 4:
                    String buscaCpfRemove = s.nextLine();
                    String retornoRemove = "Cliente não encontrado";
                    // for (Cliente l : listaCliente){
                    //     if (l.getCpf().equals(buscaCpfRemove)){
                    //         listaCliente.remove(l);
                    //         retornoRemove = "Cliente removido";
                    //     }
                    // }
                    
                    boolean removido = listaCliente.removeIf(l -> l.getCpf().equals(buscaCpfRemove));
                    if (removido)
                        retornoRemove = "Cliente removido";
                    System.out.println(retornoRemove);
                    break;
                case 5:
                    listaCliente.clear();
                    System.out.println("Lista apagada.");
                    break;
                    
                default:
                    break;
            }
        }while(op != 6);
        
        s.close();
    }
    
    // outros métodos, se necessário
}

class Cliente{
    private String nome;
    private String cpf;
    private int idade;
    
    public Cliente(String nome, String cpf, int idade){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getCpf(){
        return cpf;
    }
    
    public int getIdade(){
        return idade;
    }
}