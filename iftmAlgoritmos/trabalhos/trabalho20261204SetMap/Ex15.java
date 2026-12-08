import java.util.*;

public class Ex15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Armazena todos os participantes distintos no geral
        Set<String> participantesDistintos = new HashSet<>();

        // Associa o nome da oficina (String) ao conjunto de participantes dela (Set<String>)
        Map<String, Set<String>> oficinas = new HashMap<>();

        while (scanner.hasNext()) {
            String codigo = scanner.next();

            // Encerra a leitura quando o código for "fim"
            if (codigo.equals("fim")) {
                break;
            }

            // Lê o nome da oficina
            String oficina = scanner.next();

            // 1. Adiciona ao conjunto geral (duplicados são ignorados automaticamente)
            participantesDistintos.add(codigo);

            // 2. Se a oficina ainda não existe no mapa, cria um novo HashSet para ela e adiciona o código
            oficinas.computeIfAbsent(oficina, k -> new HashSet<>()).add(codigo);
        }

        // Saída formatada conforme o enunciado
        System.out.println("Participantes distintos: " + participantesDistintos.size());

        for (Map.Entry<String, Set<String>> entry : oficinas.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().size());
        }

        scanner.close();
    }
}