package trabalhos.Lista06ExSala;

public class Pessoa {
    private String nome;
    private String local;
    private Universidade universidade;

    public Pessoa(String nome, String local){
        this.nome = nome;
        this.local = local;
    }

    public String exibe(){
        //Validar com clarimundo, no exemplo dele tem idade e sexo.
        return "Nome: " + nome  + "\nLocal: " + local;
    }

    public void setUniveridade(Universidade universidade){
        this.universidade = universidade;
    }

    public Universidade getUniversidade(){
        return universidade;
    }

}
