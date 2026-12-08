package aulas.aula20261103Collection;

import java.util.ArrayList;
import java.util.Scanner;

public class Ex01ArrayList{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        //declarar o meu array
        ArrayList<String> lista = new ArrayList<>();
        // ArrayList<String> lista = new ArrayList<String>(); //Não é necessário colocar o tipo do lado erquerdo, mas é bom tipar.

        lista.add("IFTM");
        lista.add("UFU");
        // lista.add(1, "UFTM");
        // lista.add(0, "USP");
        //lista.addAll(2.0);

        System.out.println(lista);

    }
}