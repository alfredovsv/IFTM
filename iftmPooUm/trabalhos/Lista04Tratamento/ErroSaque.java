package trabalhos.Lista04Tratamento;

public class ErroSaque extends Exception {
    private double saldo;
    private double saque;

    public  ErroSaque(double saldo, double saque){
        super();
        this.saldo = saldo;
        this.saque = saque;

    }

    @Override 
    public String toString(){
        return "Não foi possível sacar " + saque + " seu saldo é " + saldo + " sendo insuficiente!";
    }

}
