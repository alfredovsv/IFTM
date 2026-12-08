package aulas.aula20261201Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);


        //----- Conta qte de caracteres
        Map<Character, Integer> contCar = new HashMap<>();

        String texto = s.nextLine();

        for (int i = 0 ; i < texto.length(); i++){
            int qteAtual = contCar.getOrDefault(texto.charAt(i),0);
            contCar.put(texto.charAt(i), qteAtual+1);
        }

        System.out.println(contCar);

        //Aprsenta as chaves no caso do meu nome completo [ , A, a, c, d, e, f, i, l, n, o, r, S, s, t, V]
        System.out.println(contCar.keySet());
        System.out.println(contCar.values());
    }
}
