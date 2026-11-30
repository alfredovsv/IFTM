package trabalhos.Lista06ExSala;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        //Vamos fazer estatico primeiro um MVP basico

        //Cria univerdade e departamento
        Universidade uni1 = new Universidade("UFU");
        uni1.criaDepartamento("Matemática","Bloco A - Santa Mônica");
        uni1.criaDepartamento("Geografica","Bloco B - Santa Mônica");
        uni1.criaDepartamento("Medicina","Bloco A - Umuarama");


        //Cria as pessoas
        ArrayList<Pessoa> listaPessoa = new ArrayList<>();
        listaPessoa.add(new Pessoa("Alfredo", "Matemática")) ;
        listaPessoa.get(0).setUniveridade(uni1);

        listaPessoa.add(new Pessoa("João", "Geografia")) ;
        listaPessoa.get(1).setUniveridade(uni1);

        listaPessoa.add(new Pessoa("Maria", "Medicina")) ;
        listaPessoa.get(2).setUniveridade(uni1);


        //imprimi relatório
        System.out.println("------------------------");
        System.out.println(uni1.exibe());
        System.out.println("------------------------");
        System.out.println("DEPARTAMENTOS");
        
        int index = 1;
        for (Departamento dep : uni1.getDepartamentos()) {
            System.out.println(""+ index + ")" + dep.exibe());
            index++;
        }
        System.out.println("------------------------");

        System.out.println("PESSOAS CADASTRAS NA " + uni1.getNome() );
        for (Pessoa pes : listaPessoa){
            System.out.println(pes.exibe());
        }

        // //CLARIMUNDO INFORMOU QUE PODERIA SER DE FORMA ESTATICA, SEM ENTRADAS VIA SCANNER
        // Scanner ler = new Scanner(System.in);
        // ArrayList<Universidade> univerdades = new ArrayList<>();
        // ArrayList<Pessoa> pessoas = new ArrayList<>();

        // int op = 0;
        // do{
        //     System.out.println("----- MENU -----");
        //     System.out.println("1 - Castrado de Univerdade");
        //     System.out.println("2 - Cadastro de Pessoa");
        //     System.out.println("3 - Relatório");
        //     System.out.println("4 - Sair");

        //     op = ler.nextInt();
        //     ler.nextLine(); //limpa buffer

        //     switch(op){
        //         case 1:
        //             //univerdades.add(cadastroUniversidade(ler));
        //             break;
        //         case 2:

        //             break;
        //         case 3:
        //             break;
        //         case 4:
        //             break;
        //         default:
        //             break;


        //     }

        // }while(op != 4);
  
        // ler.close();
    }

    public Universidade cadastroUniversidade(Scanner ler){
        System.out.print("Nome Universidade: ");
        Universidade universidade = new Universidade(ler.nextLine());

        System.out.println("----- Departamentos -----");
        int continua = 1;
        
        do{
            System.out.print("Nome Departamento: ");
            String nomeDepartamento = ler.nextLine();
            System.out.print("Localizacao: ");
            String localizacao = ler.nextLine();
            universidade.criaDepartamento(nomeDepartamento, localizacao);

            System.out.println("Cadastrar mais departamento (1 - SIM | 2 - NÃO)");
            continua = ler.nextInt();
            ler.nextLine(); //Limpa buffer
        }while(continua == 1);

        return universidade;

    }

    public static void cadastroPessoa(Scanner ler, Universidade universidade){
        System.out.print("Nome Pessoa: ");
        String nome = ler.nextLine();
        System.out.print("Localicacao: ");
        String local = ler.nextLine();


    }

    /**
     * Exibe um relatorio da universidade, seus departamentos, e pessoas
     */
    public static void relatorioUnividadedade(){
        
    }
}
