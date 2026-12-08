package trabalhos.Lista07Simulado;

public class Especial {
    private float limite;
    private int tempo;

    public Especial() {
    }

    public Especial(float limite, int tempo) {
        this.limite = limite;
        this.tempo = tempo;
    }

    public float getLimite() {
        return limite;
    }

    public float defineTaxacao(float saldo) {
        if (tempo < 12) {
            return 0.002f; // 0.2%
        } else if (tempo >= 12 && tempo <= 23) {
            if (saldo <= 0) {
                return 0.002f; // 0.2%
            } else {
                return 0.0015f; // 0.15%
            }
        } else { // tempo > 23
            if (saldo <= 0) {
                return 0.0015f; // 0.15%
            } else {
                return 0.001f; // 0.1%
            }
        }
    }
}
