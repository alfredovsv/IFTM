import java.util.Scanner;
import java.util.ArrayList;

public class Ex06
{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        ArrayList<Contato> lista_contatos = new ArrayList<>();
        
        // implemente a lógica do exercício
        int op = 0;
        do{
            System.out.print("Menu 1-Inserir, 2-Listar, 3-Sair");
            op = s.nextInt();
            s.nextLine(); //Limpara o buffer
            
            if(op == 1){
                String nome = s.nextLine();
                String telefone = s.nextLine();
                String celular = s.nextLine();
                String email = s.nextLine();
                
                lista_contatos.add(new Contato(nome,telefone,celular,email));
                System.out.println("Contato inserido.");
                
            }else if(op == 2){
                if (lista_contatos.isEmpty())
                    System.out.println("Nenhum contato cadastrado.");
                else{
                    for (Contato c : lista_contatos){
                        System.out.println("Nome: " + c.getNome() 
                        + " | Telefone: " + c.getTelefone() 
                        + " | Celular: " + c.getCelular()
                        + " | Email: " + c.getEmail()
                        );
                    }
                }
                    
                
            }
            
        }while(op != 3);
        s.close();
    }
    
    // outros métodos, se necessário


public static class Contato{
    private String nome, telefone, celular, email;
    
    public Contato(String nome, String telefone, String celular, String email){
        this.nome = nome;
        this.telefone = telefone;
        this.celular = celular;
        this.email = email;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setTelefone(String telefone){
        this.telefone = telefone;
    }
    
    public void setCelular(String celular){
        this.celular = celular;
    }
    
    public void setEmail (String email){
        this.email = email;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getTelefone(){
        return telefone;
    }
    
    public String getCelular(){
        return celular;
    }
    
    public String getEmail(){
        return email;
    }
}
}