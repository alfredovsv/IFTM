import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Ex03 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        // implemente a lógica da questão
        
        String cliente = s.nextLine();
        Double valor = 0.0;
        //s.nextLine(); //limpa buff
        Integer qte = 1;
        
        Map<String, Compra> listaCompra = new HashMap<>();
        
       while (!cliente.equalsIgnoreCase("Fim")){
            valor = s.nextDouble();
            s.nextLine(); //limpa buffer
            
            // clientes.put(cliente, listaCompra.getOrDefault(cliente, 0.0).valor + valor);
            // clientes.put(cliente, listaCompra.getOrDefault(cliente, 0).qte)
            
            
            
            if (listaCompra.get(cliente) !=null){
                valor = listaCompra.get(cliente).valorTotal + valor;
                qte = listaCompra.get(cliente).qteTotal + qte;
            }
                
            Compra compra = new Compra(valor, qte);
            
            listaCompra.put(cliente, compra);
            
            //System.out.println(listaCompra);
            cliente = s.nextLine();
            qte = 1;
            // if (!cliente.equalsIgnoreCase("fim")){
            //     valor = s.nextDouble();
                
            // }
            
       }
        //System.out.println(listaCompra);
        Double maior = 0.0;
        for (String k : listaCompra.keySet()){
            Compra c = listaCompra.get(k);
            //System.out.printf("%s - %f compras(s) - total %.2f ", k, compra.qte, compra.valor);
            // System.out.print(k + " - " + compra.qte + " compras(s)");
            // System.out.printf(" - total %.2f\n", compra.valor);
            System.out.printf( k + " - " + c.qteTotal + " compras(s) - total %.2f \n", c.valorTotal);
            
            if (c.valorTotal > maior){
                cliente = k;
                maior = c.valorTotal;
            }
            
        }
        
        System.out.printf("Maior cliente: " + cliente + " (%.2f)" , maior);
        
        
        s.close();
    }
    // outros métodos, se necessário
}

class Compra {
    public Double valorTotal;
    public Integer qteTotal;
    
    public Compra (Double valorTotal, Integer qteTotal){
        this.valorTotal = valorTotal;
        this.qteTotal = qteTotal;
    }
}
