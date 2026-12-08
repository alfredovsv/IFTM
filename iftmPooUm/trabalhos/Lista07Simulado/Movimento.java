package trabalhos.Lista07Simulado;

public class Movimento {
    public final static int SACAR = 0;
    public final static int DEPOSITAR = 1;

    private String data;
    private Conta conta;
    private String historico;
    private float valor;
    private int operacao;
    private float saldoAnterior;

    public Movimento(String data, Conta conta, String historico, float valor, int operacao) {
        this.data = data;
        this.conta = conta;
        this.historico = historico;
        this.valor = valor;
        this.operacao = operacao;
    }

    public boolean movimentar() {
        this.saldoAnterior = conta.getSaldo();
        if (this.operacao == Conta.SACAR || this.operacao == Conta.DEPOSITAR) {
            return conta.movimentar(this.valor, this.operacao);
        }
        return false;
    }

    public boolean movimentar(Especial especial) {
        this.saldoAnterior = conta.getSaldo();
        if (this.operacao == Conta.SACAR || this.operacao == Conta.DEPOSITAR) {
            return conta.movimentar(this.valor, this.operacao, especial);
        }
        return false;
    }

    public String getData() {
        return data;
    }

    public String getHistorico() {
        return historico;
    }

    public float getValor() {
        return valor;
    }

    public int getOperacao() {
        return operacao;
    }
}
