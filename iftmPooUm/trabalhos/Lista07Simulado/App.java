package trabalhos.Lista07Simulado;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lista de credenciais autorizadas no formato "usuario:senha"
        List<String> credenciaisAutorizadas = new ArrayList<>();
        credenciaisAutorizadas.add("admin:12345@");
        credenciaisAutorizadas.add("gerente:abc12#");

        Transacao transacao = new Transacao();
        Cliente cliente = new Cliente("Alfredo", "111.222.333-44");
        
        // 1 = Conta Comum | 2 = Conta Especial
        int tipo = 1; 
        Conta conta = new Conta(102030, cliente, 450.0f);
        Especial especial = new Especial(1000.0f, 15); //Deixei aqui para simular quando esepcial

        float saldoInicial = conta.getSaldo();

        if (tipo == 1) {
            transacao.realizarTransacao("18/07/2014", conta, "Depósito em dinheiro.", 100.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("18/07/2014", conta, "Pagamento conta luz.", 50.0f, Conta.SACAR);
            transacao.realizarTransacao("18/07/2014", conta, "Pagamento conta telefone.", 120.0f, Conta.SACAR);
            transacao.realizarTransacao("18/07/2014", conta, "Transferência entre contas.", 850.0f, Conta.DEPOSITAR);
        } else {
            transacao.realizarTransacao("18/07/2014", conta, especial, "Depósito em dinheiro.", 100.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("18/07/2014", conta, especial, "Pagamento conta luz.", 50.0f, Conta.SACAR);
            transacao.realizarTransacao("18/07/2014", conta, especial, "Pagamento conta telefone.", 120.0f, Conta.SACAR);
            transacao.realizarTransacao("18/07/2014", conta, especial, "Transferência entre contas.", 850.0f, Conta.DEPOSITAR);
        }

        Validacao validacao = new Validacao();
        int tentativas = 0;
        boolean autenticado = false;

        while (tentativas < 3 && !autenticado) {
            System.out.print("Digite o usuário: ");
            String usuario = sc.nextLine();
            System.out.print("Digite a senha: ");
            String senha = sc.nextLine();

            if (validacao.validaSenha(usuario + ":" + senha, credenciaisAutorizadas)) {
                autenticado = true;
            } else {
                tentativas++;
                System.out.println("Usuário ou senha inválidos! Tentativa " + tentativas + " de 3.\n");
            }
        }

        if (!autenticado) {
            System.out.print("Você excedeu 3 tentativas. Deseja redefinir o usuário e a senha? (S/N): ");
            String opcao = sc.nextLine();

            if (opcao.equalsIgnoreCase("S")) {
                System.out.print("Informe o usuário: ");
                String novoUsuario = sc.nextLine();
                System.out.print("Informe a nova senha (mín. 6 caracteres, 1 número e 1 especial $, # ou @): ");
                String novaSenha = sc.nextLine();

                if (validacao.validarRegrasSenha(novaSenha)) {
                    redefinirCredencial(novoUsuario, novaSenha, credenciaisAutorizadas);
                    System.out.println("Credenciais atualizadas com sucesso!");
                    autenticado = true;
                } else {
                    System.out.println("A senha não atende aos requisitos de segurança. Encerrando aplicação.");
                }
            } else {
                System.out.println("Aplicação finalizada.");
            }
        }

        if (autenticado) {
            exibirRelatorio(tipo, conta, saldoInicial, transacao);
        }

        sc.close();
    }

    private static void redefinirCredencial(String usuario, String novaSenha, List<String> lista) {
        for (int i = 0; i < lista.size(); i++) {
            String item = lista.get(i);
            if (item.startsWith(usuario + ":")) {
                // Caso o usuário já esteja na lista, só redefine a senha
                lista.set(i, usuario + ":" + novaSenha);
                return;
            }
        }
        // Caso contrário, insere na lista
        lista.add(usuario + ":" + novaSenha);
    }

    private static void exibirRelatorio(int tipo, Conta conta, float saldoInicial, Transacao transacao) {
        String tipoContaStr = (tipo == 1) ? "Conta Comum" : "Conta Especial";
        System.out.println("\nEmitindo Extrato da " + tipoContaStr);
        System.out.println("Número: " + conta.getNumero());
        System.out.println("Correntista: " + conta.getCorrentista().getNome());
        System.out.println("Saldo anterior: " + saldoInicial);

        for (Movimento m : transacao.getMovimentos()) {
            if (m != null) {
                System.out.println("Data: " + m.getData());
                System.out.println("Histórico: " + m.getHistorico());
                System.out.println("Valor: " + m.getValor());
                String opStr = (m.getOperacao() == Conta.DEPOSITAR) ? "Depósito" : "Saque";
                System.out.println("Operação: " + opStr);
            }
        }

        System.out.println("Saldo atual: " + conta.getSaldo());
    }
}