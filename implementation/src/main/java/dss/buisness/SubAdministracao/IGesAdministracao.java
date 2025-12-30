package dss.buisness.SubAdministracao;

import java.util.List;

public interface IGesAdministracao {
    List<String> calculaEstatisticasTodosRestaurantes() throws Exception;
    List<String> calculaEstatisticasRestaurante(int idRestaurante) throws Exception;
    boolean autenticaAdministrador(String admin, String password);
    boolean autenticaGerente(String gerente, String password);
    String enviaMensagem(String mensagem, String admin);
}
