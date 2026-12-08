package aulas.aula20261117Set;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class Ex02 {
    public static void main(String[] args) {
        Set<String> variavelHashSet = new LinkedHashSet<>();
    ArrayList<String> variavelArrayList = new ArrayList<>();
    String base="a";
    for(
    int i = 0;i<10;i++)
    {
        variavelHashSet.add(base);
        variavelArrayList.add(base);
        base += "a";
    }
    System.out.println("Listas:");
    for( String texto : variavelArrayList)
    {
        System.out.println(texto);
    }
    System.out.println("Conjuntos:");

    for(String texto : variavelHashSet)
    {
        System.out.println(texto);
    }
    }
    
}
