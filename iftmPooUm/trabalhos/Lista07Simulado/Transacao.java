package trabalhos.Lista07Simulado;

import java.util.ArrayList;
import java.util.List;

public class Transacao {
    private List<Movimento> movimentos;

    public Transacao() {
        this.movimentos = new ArrayList<>();
    }

    public boolean realizarTransacao(String data, Conta conta, String historico, float valor, int operacao) {
        Movimento mov = new Movimento(data, conta, historico, valor, operacao);
        if (mov.movimentar()) {
            movimentos.add(mov);
            return true;
        }
        return false;
    }

    public boolean realizarTransacao(String data, Conta conta, Especial especial, String historico, float valor, int operacao) {
        Movimento mov = new Movimento(data, conta, historico, valor, operacao);
        if (mov.movimentar(especial)) {
            movimentos.add(mov);
            return true;
        }
        return false;
    }

    public void estornarTransacao() {
        for (int i = 0; i < movimentos.size(); i++) {
            movimentos.set(i, null);
        }
    }

    public List<Movimento> getMovimentos() {
        return movimentos;
    }
}