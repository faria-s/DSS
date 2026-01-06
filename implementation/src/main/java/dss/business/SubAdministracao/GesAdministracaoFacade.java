package dss.business.SubAdministracao;

import dss.data.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GesAdministracaoFacade implements IGesAdministracao {
  private final RestauranteDAO restauranteDAO;


  public GesAdministracaoFacade() {
    this.restauranteDAO = new RestauranteDAO();
  }

  public List<String> calculaEstatisticasTodosRestaurantes(){
      try{
          List<String> res = new ArrayList<>();

          List<Restaurante> restaurantes = restauranteDAO.getAll();
          for (Restaurante restaurante : restaurantes) {
              res.add("Estatísticas do Restaurante: " + restaurante.getNome());
              res.addAll(calculaEstatisticasRestaurante(restaurante.getId()));
              res.add("--------------------------------------------------");
          }

          return res;
      } catch(Exception e){
          throw new RuntimeException(e);
      }
  }

  public List<String> calculaEstatisticasRestaurante(int idRestaurante) {
      try{
          List<String> res = new ArrayList<>();

          Restaurante restaurante = restauranteDAO.get(idRestaurante);
          if (restaurante == null) {
          }

          res.add("Tarefas realizadas: " + countTarefasRealizadasRestaurante(idRestaurante));
          res.add("Pedidos realizados: " + countPedidosRealizadosRestaurante(idRestaurante));

          Map<String, Integer> pedidosPorPosto = countPedidosPorPostoRestaurante(idRestaurante);
          for (Map.Entry<String, Integer> e : pedidosPorPosto.entrySet()) {
              res.add("Pedidos no Posto " + e.getKey() + ": " + e.getValue());
          }

          return res;
      } catch(Exception e){
          throw new RuntimeException("Restaurante não encontrado.", e);
      }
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


  public String enviaMensagem(String mensagem, String admin){
      return "Mensagem enviada com sucesso.";
    }

    @Override
    public float calculaFaturacao(int nr){
      try{
          return this.restauranteDAO.get(nr).getFaturacao();
      } catch (Exception e){
          throw new RuntimeException("Erro calcular Faturacao: ",e);
      }
    }

    @Override
    public Duration mediaPedido(int nr){
        try{
            return this.restauranteDAO.get(nr).getMediaPedido();
        } catch (Exception e){
            throw new RuntimeException("Erro calcular Faturacao: ",e);
        }
    }

    @Override
    public List<Integer> getRestaurantesIds(){
        try{
            return this.restauranteDAO.getAllKeys();
        } catch (Exception e){
            throw new RuntimeException("Erro a conseguir ids restuarantes: ",e);
        }
    }

    @Override
    public String getNomeRestaurante(int nr){
        try{
            return this.restauranteDAO.get(nr).getNome();
        } catch (Exception e){
            throw new RuntimeException("Erro a conseguir nome restaurante: ",e);
        }
    }
}