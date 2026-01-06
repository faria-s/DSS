package dss.business.SubAdministracao;

import java.time.Duration;
import java.util.List;

public interface IGesAdministracao {
    List<String> calculaEstatisticasTodosRestaurantes();
    List<String> calculaEstatisticasRestaurante(int idRestaurante);
    String enviaMensagem(String mensagem, String admin);

    float calculaFaturacao(int nr);

    Duration mediaPedido(int nr);

    List<Integer> getRestaurantesIds();

    String getNomeRestaurante(int nr);
}
