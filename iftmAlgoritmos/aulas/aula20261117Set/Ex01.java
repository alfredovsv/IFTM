package aulas.aula20261117Set;

import java.util.*;

public class Ex01 {
    public static void main(String[] args) {
        HashSet<String> texto = new HashSet<>();
        Set<String> cidades = new HashSet<>();

        texto.add("IFTM");
        texto.add("IFTM2");
        texto.add("IFTM3");
        texto.add("IFTM4");

        System.out.println(texto);

        //removando
        texto.remove("IFTM3");
        System.out.println(texto);

        //removendo o que não tem
        System.out.println(texto.remove("IFTM40")); //retorna face
        
        //foreach funciona normal
        for (String t : texto)
            System.out.println(t);

        //tetando adcionar o que já existe
        System.out.println(texto.add("IFTM"));

        



    }
}
