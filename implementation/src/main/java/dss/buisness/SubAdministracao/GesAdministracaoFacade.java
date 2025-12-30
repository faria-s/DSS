package dss.buisness.SubAdministracao;

import dss.data.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GesAdministracaoFacade implements IGesAdministracao {
  /* =======================
      DAOs
      ======================= */
  private final RestauranteDAO restauranteDAO;


  public GesAdministracaoFacade() {
    this.restauranteDAO = new RestauranteDAO();
  }

  public List<String> calculaEstatisticasTodosRestaurantes() throws Exception {
    List<String> res = new ArrayList<>();

    List<Restaurante> restaurantes = restauranteDAO.getAll();
    for (Restaurante restaurante : restaurantes) {
      res.add("Estatísticas do Restaurante: " + restaurante.getNome());
      res.addAll(calculaEstatisticasRestaurante(restaurante.getId()));
      res.add("--------------------------------------------------");
    }

    return res;
  }

  public List<String> calculaEstatisticasRestaurante(int idRestaurante) throws Exception {
    List<String> res = new ArrayList<>();

    Restaurante restaurante = restauranteDAO.get(idRestaurante);
    if (restaurante == null) {
      throw new Exception("Restaurante não encontrado.");
    }

    res.add("Tarefas realizadas: " + countTarefasRealizadasRestaurante(idRestaurante));
    res.add("Pedidos realizados: " + countPedidosRealizadosRestaurante(idRestaurante));

    Map<String, Integer> pedidosPorPosto = countPedidosPorPostoRestaurante(idRestaurante);
    for (Map.Entry<String, Integer> e : pedidosPorPosto.entrySet()) {
      res.add("Pedidos no posto " + e.getKey() + ": " + e.getValue());
    }

    return res;
  }

  private int countTarefasRealizadasRestaurante(int idRestaurante) throws Exception {
      return restauranteDAO.getNumeroTarefasPorRestaurante(idRestaurante);
  }

  private int countPedidosRealizadosRestaurante(int idRestaurante) throws Exception {
    return restauranteDAO.getNumeroPedidosPorRestaurante(idRestaurante);
  }

  private Map<String, Integer> countPedidosPorPostoRestaurante(int idRestaurante) {
        List<Integer> pedosPorPostoIds = restauranteDAO.getPedidosPorPostoIds(idRestaurante);

        Map<String, Integer> pedidosPorPosto = new LinkedHashMap<>();
        for (Integer postoId : pedosPorPostoIds) {
          String postoNome = restauranteDAO.getPostoNomePorId(postoId);
          int count = restauranteDAO.getNumeroPedidosPorPosto(idRestaurante, postoId);
          pedidosPorPosto.put(postoNome, count);
        }
        return pedidosPorPosto;
  }

  public boolean autenticaAdministrador(String admin, String password) {
    Administrador ad = new Administrador(admin, password);
    return ad.autenticaAdministrador(admin, password);
  }

  public boolean autenticaGerente(String gerente, String password){
    Gerente gerente1 = new Gerente(gerente, password);
    return  gerente1.autenticaGerente(gerente, password);
  }

  public String enviaMensagem(String mensagem, String admin){

      System.out.println("Mensagem enviada pelo administrador " + admin + ": " + mensagem);
      return "Mensagem enviada com sucesso.";
    }

}