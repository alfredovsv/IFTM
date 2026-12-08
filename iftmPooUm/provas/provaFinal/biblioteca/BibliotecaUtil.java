package biblioteca;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;


public class BibliotecaUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private BibliotecaUtil() {                    
    }

    public static String formatarData(LocalDate data) {
        if (data == null) {
            return "-";
        }
        return data.format(FORMATTER);           
    }

    
    public static long calcularDiasAtraso(LocalDate prevista, LocalDate devolucao) {
        long dias = ChronoUnit.DAYS.between(prevista, devolucao);
        if (dias < 0) {
            return 0;
        }
        return dias;
    }

    // No diagrama: validarTexto():boolean SEM parâmetro. Sem receber o texto
    // não há o que validar, então o método recebe a String a ser validada.
    public static boolean validarTexto(String texto) {
        return texto != null && texto.trim().length() > 0;   // não pode ser vazio
    }
}
