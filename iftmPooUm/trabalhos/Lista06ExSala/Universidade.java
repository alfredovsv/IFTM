package trabalhos.Lista06ExSala;

import java.util.ArrayList;

public class Universidade {
    private String nome;
    private ArrayList<Departamento> departamentos;

    public Universidade(String nome){
        this.nome = nome;
        this.departamentos = new ArrayList<>();
    }

    public void criaDepartamento(String nome, String localizacao){
        departamentos.add(new Departamento(nome, localizacao));
    }

    public String exibe(){
        return "UNIVERCIDADE: " + nome;
    }

    public ArrayList<Departamento> getDepartamentos(){
        return departamentos;
    }

    public String getNome(){
        return nome;
    }
}
