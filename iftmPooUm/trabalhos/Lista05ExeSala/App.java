package trabalhos.Lista05ExeSala;


import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        System.out.println("--- INICIALIZANDO SISTEMA DE ESTOQUE ---");
        // 1. Cadastrar pelo menos 3 produtos diferentes (Ex: Notebook, Mouse, Teclado).
        // Clarimundo, vou cadastrar direto e se der tempo melhoro com scanner
        ArrayList<Produto> produtos = new ArrayList<Produto>();
        produtos.add( new Produto("Notebook", 20, 5000));
        produtos.add(new Produto("Mouse", 50, 90.00));
        produtos.add(new Produto("Teclado", 40, 200.00));
     
       
        // 2. Exibir na tela o total de tipos de produtos cadastrados utilizando o método estático de Produto.
        //?? NÃO ENTENDI? Mas vou pegar a classe produto o totalProdutosCadastrados, e verificar com clarimundo se seria isso.
        System.out.println("TOTAL DE PRODUTOS CADASTRADOS " + Produto.getTotalProdutosCadastrados());

        //Vou tratar os processamentos das vendas
        try{
            // 3. Executar pelo menos uma simulação de venda bem-sucedida e mostrar o estoque atualizado do
            // item vendido.
            //Tentando vender 2 Notebooks sem promoção...
            Venda venda1 = new Venda(2);
            venda1.processarVenda(produtos.get(0));
            System.out.println("----------------------------");


            // 4. Executar pelo menos uma simulação de venda mal-sucedida (tentando vender mais do que há
            // em estoque) e verificar se o sistema bloqueia a transação.
            //Tentando vender 6 Teclados (Estoque atual é 5)...
//            Venda venda2 = new Venda(41);
//            venda2.processarVenda(produtos.get(2));
//            System.out.println("----------------------------");
// Professor Clarimundo Comentei, pois gero o expction aqui, ok?!
            // 5. Executar pelo menos uma situação de um produto que foi vendido sem promoção e depois com promoção, ambas situações com a mesma quantidade vendida.
            produtos.get(1).setPromocao(true); //Coloquie o produto na promoção
            Venda venda3 = new Venda(1);
            venda3.processarVenda(produtos.get(1));
            System.out.println("----------------------------");
            Venda venda4 = new Venda(4);
            venda4.processarVenda(produtos.get(1));
            System.out.println("----------------------------");

            
          

        }catch(IllegalArgumentException ex){
            System.out.println(ex.getMessage());
        }catch(Exception ex){
              System.out.println("Erro inesparado");
        }finally{
            // 6. Ao final, exibir o faturamento total consolidado do mês, chamando o método estático da classe
            System.out.println("--- FECHAMENTO DO MÊS ---");
            System.out.println("Total de vendas do mês: " + EstoqueUtil.formatarMoeda(Venda.getTotalVendasMes()));

        }
        
    }

}
