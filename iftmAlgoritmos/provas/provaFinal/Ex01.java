import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Ex01 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        // implemente a lógica da questão
        int n = s.nextInt();
        s.nextLine(); //limpa buffer
        
        List<Double> lista = new ArrayList<>();
        for (int i = 0; i < n; i++)
            lista.add(s.nextDouble());
        
        Double maior = 0.0;
        Double menor = lista.get(0);
        Double media = 0.0;
        Double soma = 0.0;
        
        System.out.print("Temperaturas:");
        for (Double l : lista){
            System.out.print(" " + l);
            if (l > maior)
                maior = l;
                
            if (l < menor)
                menor = l;
            
            soma += l;
        }
        
        media = soma / lista.size();
        
        int acimaMedia = 0;
        for (Double l : lista){
            if (l > media)
                acimaMedia++;
        }
        
        System.out.println("\nMaior: " + maior);
        System.out.println("Menor: " + menor);
        System.out.println("Média: " + media);
        System.out.println("Acima da média: " + acimaMedia);
        
        
        s.close();
    }
    // outros métodos, se necessário
}
