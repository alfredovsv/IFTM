package biblioteca;

public class Multa {

    private double valor;
    private boolean paga;                         // no diagrama: "booblean" (erro de digitação)
    public static final double VALOR_DIARIO = 2.00;   // constante: R$ 2,00 por dia de atraso

    // Recebe os dias de atraso e calcula o valor
    public Multa(long diasAtraso) {
        valor = diasAtraso * VALOR_DIARIO;
        paga = false;
    }

    public void pagar() {
        paga = true;
    }

    public boolean isPaga() {
        return paga;
    }

    // getter necessário: mostrar o valor da multa para o aluno
    public double getValor() {
        return valor;
    }
}
