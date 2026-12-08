package trabalhos.Lista07Simulado;

import java.util.List;

public class Validacao {

    public boolean validaSenha(String credencial, List<String> autorizados) {
        return autorizados.contains(credencial);
    }

    public boolean validarRegrasSenha(String senha) {
        if (senha == null || senha.length() < 6) {
            return false;
        }
        boolean temEspecial = false;
        boolean temDigito = false;

        for (char c : senha.toCharArray()) {
            if (c == '$' || c == '#' || c == '@') {
                temEspecial = true;
            }
            if (Character.isDigit(c)) {
                temDigito = true;
            }
        }
        return temEspecial && temDigito;
    }
}