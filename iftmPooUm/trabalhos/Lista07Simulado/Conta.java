package trabalhos.Lista07Simulado;


public class Conta {
    public final static int SACAR = 0;
    public final static int DEPOSITAR = 1;

    private int numero;
    private Cliente correntista;
    private float saldo;

    public Conta() {
    }

    public Conta(int numero, Cliente correntista, float saldo) {
        this.numero = numero;
        this.correntista = correntista;
        this.saldo = saldo;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCorrentista() {
        return correntista;
    }

    public float getSaldo() {
        return saldo;
    }

    public void depositar(float valor) {
        this.saldo += valor;
    }

    public void depositar(float valor, Especial especial) {
        // Se o saldo >= 0, o limite não foi usado até o momento do depósito -> cobra 0.05%
        if (this.saldo >= 0) {
            float taxa = valor * 0.0005f;
            this.saldo += (valor - taxa);
        } else {
            // Se usou o limite (saldo < 0), não é cobrada taxa
            this.saldo += valor;
        }
    }

    public boolean sacar(float valor) throws Restricao {
        float taxa = valor * 0.005f; // 0.5%
        float totalSaque = valor + taxa;

        if (this.saldo >= totalSaque) {
            this.saldo -= totalSaque;
            return true;
        } else {
            throw new Restricao(totalSaque, this.saldo);
        }
    }

    public boolean sacar(float valor, Especial especial) throws Restricao {
        float percentualTaxa = especial.defineTaxacao(this.saldo);
        float taxa = valor * percentualTaxa;
        float totalSaque = valor + taxa;

        if ((this.saldo + especial.getLimite()) >= totalSaque) {
            this.saldo -= totalSaque;
            return true;
        } else {
            throw new Restricao(totalSaque, this.saldo + especial.getLimite());
        }
    }

    public boolean movimentar(float valor, int operacao) {
        if (operacao == DEPOSITAR) {
            depositar(valor);
            return true;
        } else if (operacao == SACAR) {
            try {
                return sacar(valor);
            } catch (Restricao e) {
                System.out.println(e.toString());
                return false;
            }
        }
        return false;
    }

    public boolean movimentar(float valor, int operacao, Especial especial) {
        if (operacao == DEPOSITAR) {
            depositar(valor, especial);
            return true;
        } else if (operacao == SACAR) {
            try {
                return sacar(valor, especial);
            } catch (Restricao e) {
                System.out.println(e.toString());
                return false;
            }
        }
        return false;
    }
}
