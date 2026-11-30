/**AULA DE SÁBADO LETIVO

Faça um programa que receba do usuário o saldo da conta dele e o valor de um saque que deverá ser realizado. Chame o método verificaSaldo( double, double ) : booblean que irá verificar se o saldo é suficiente. Se sim, faça o saque e retorne true. Se não trate a exceção no main( ). */

package trabalhos.Lista04Tratamento;

import java.util.Scanner;

public class sistemaSaque {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        
        try{
            //receba do usuário o saldo da conta
            System.out.print("Digite o saldo: ");
            double saldo = s.nextDouble();

            //valor de um saque 
            System.out.print("Digite o saldo: ");
            double saque = s.nextDouble();

            if(verificaSaldo(saldo, saque))
                System.out.println("Saque realizado com sucesso");
          

        }
        catch(ErroSaque ex1){
            System.err.println(ex1.toString());
        }
        catch(Exception ex2){
            System.err.println("Erro, alguma entrada não esperada.");
        }
    


    }

    public static boolean verificaSaldo (double saldo, double saque) throws ErroSaque{
        if ((saldo - saque) < 0) {
            throw new ErroSaque(saldo, saque);
        }
        return true;
    }

}
