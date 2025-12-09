package dss.buisness.SubEstatisticas;

import java.util.List;

public interface IGesEstatisticas {
    public List<String> calculaEstatisticas();
    public boolean autenticaAdministrador(String admin, String password);
    public String enviaMensagem(String mensagem, String admin);
}
