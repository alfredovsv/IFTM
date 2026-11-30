package trabalhos.Lista05ExeSala;

public class EstoqueUtil {
    private EstoqueUtil() { } // impede instanciação

    public static boolean temEstoqueDisponivel(int estoqueAtual, int quantidadeDesejada) {
        return (estoqueAtual - quantidadeDesejada ) >= 0;
       
    }

    //formatarMoeda(double valor): Retorna uma String com o valor numérico formatado no padrão monetário brasileiro (ex: R$ 1.500,00).
    public static String formatarMoeda(double valor) {
        //Clarimundo ainda não utuilizadno o numformat, fiz da forma simples e objetiva
        String numero = String.format("%.2f", valor); 
        numero = numero.replace(".", ",");            
        return "R$ " + numero;
      
    }
}
