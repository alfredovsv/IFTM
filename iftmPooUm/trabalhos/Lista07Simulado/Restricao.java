package trabalhos.Lista07Simulado;

public class Restricao extends Exception {
    private float saque;
    private float saldo;

    public Restricao(float saque, float saldo) {
        this.saque = saque;
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Restrição: Saldo insuficiente! Tentativa de saque: R$ " + saque + " | Saldo disponível: R$ " + saldo;
    }
}
