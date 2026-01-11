package dss.business.SubAdministracao;

import dss.business.SubPedido.Pedido;
import dss.business.SubTarefa.EstadoTarefa;
import dss.business.SubTarefa.Posto;
import dss.business.SubTarefa.Tarefa;
import dss.data.RestauranteDAO;
import dss.data.TarefaDAO;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GesAdministracaoFacade implements IGesAdministracao {
    private final RestauranteDAO restauranteDAO;
    private final TarefaDAO tarefaDAO;

    public GesAdministracaoFacade() {
        this.restauranteDAO = new RestauranteDAO();
        this.tarefaDAO = new TarefaDAO();
    }

    public List<String> calculaEstatisticasTodosRestaurantes() {
        try {
            List<String> res = new ArrayList<>();

            for (Integer id : restauranteDAO.keySet()) {
                Restaurante restaurante = restauranteDAO.get(id);
                if (restaurante != null) {
                    res.add("Estatísticas do Restaurante: " + restaurante.getNome());
                    res.addAll(calculaEstatisticasRestaurante(restaurante.getId()));
                    res.add("--------------------------------------------------");
                }
            }

            return res;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> calculaEstatisticasRestaurante(int idRestaurante) {
        try {
            List<String> res = new ArrayList<>();

            Restaurante restaurante = restauranteDAO.get(idRestaurante);
            if (restaurante == null) {
                throw new Exception("Restaurante não encontrado: " + idRestaurante);
            }

            res.add("Tarefas realizadas: " + countTarefasRealizadas(idRestaurante));
            res.add("Pedidos realizados: " + countPedidosRealizados(idRestaurante));

            Map<String, Integer> tarefasPorPosto = countTarefasPorPosto(idRestaurante);
            for (Map.Entry<String, Integer> e : tarefasPorPosto.entrySet()) {
                res.add("Pedidos no Posto " + e.getKey() + ": " + e.getValue());
            }

            return res;
        } catch (Exception e) {
            throw new RuntimeException("Restaurante não encontrado.", e);
        }
    }

    public String enviaMensagem(String mensagem, String admin) {
        return "Mensagem enviada com sucesso.";
    }

    @Override
    public float calculaFaturacao(int nr) {
        try {
            Restaurante restaurante = this.restauranteDAO.get(nr);
            if (restaurante == null) {
                throw new Exception("Restaurante não encontrado");
            }
            return restaurante.getFaturacao();
        } catch (Exception e) {
            throw new RuntimeException("Erro calcular Faturação: ", e);
        }
    }

    @Override
    public Duration mediaPedido(int nr) {
        try {
            Restaurante restaurante = this.restauranteDAO.get(nr);
            if (restaurante == null) {
                throw new Exception("Restaurante não encontrado");
            }
            return restaurante.getMediaPedido();
        } catch (Exception e) {
            throw new RuntimeException("Erro calcular média pedido: ", e);
        }
    }

    @Override
    public List<Integer> getRestaurantesIds() {
        try {
            return this.restauranteDAO.keySet();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter IDs restaurantes: ", e);
        }
    }

    @Override
    public String getNomeRestaurante(int nr) {
        try {
            Restaurante restaurante = this.restauranteDAO.get(nr);
            if (restaurante == null) {
                throw new Exception("Restaurante não encontrado");
            }
            return restaurante.getNome();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter nome restaurante: ", e);
        }
    }

    /**
     * Conta tarefas concluídas do restaurante iterando pelos DAOs.
     */
    private int countTarefasRealizadas(int idRestaurante) throws Exception {
        Restaurante restaurante = restauranteDAO.get(idRestaurante);
        if (restaurante == null)
            return 0;

        Set<Integer> pedidosIds = new HashSet<>();
        for (Pedido pedido : restaurante.getPedidos()) {
            pedidosIds.add(pedido.getId());
        }

        int count = 0;
        for (Integer tarefaId : tarefaDAO.keySet()) {
            Tarefa tarefa = tarefaDAO.get(tarefaId);
            if (tarefa != null
                    && tarefa.getEstado() == EstadoTarefa.CONCLUIDA
                    && pedidosIds.contains(tarefa.getPedido().getId())) {
                count++;
            }
        }
        return count;
    }

    /**
     * Conta pedidos realizados do restaurante.
     */
    private int countPedidosRealizados(int idRestaurante) throws Exception {
        Restaurante restaurante = restauranteDAO.get(idRestaurante);
        return (restaurante != null) ? restaurante.getPedidos().size() : 0;
    }

    /**
     * Conta tarefas por posto do restaurante iterando pelos DAOs.
     */
    private Map<String, Integer> countTarefasPorPosto(int idRestaurante) throws Exception {
        Map<String, Integer> result = new LinkedHashMap<>();

        Restaurante restaurante = restauranteDAO.get(idRestaurante);
        if (restaurante == null)
            return result;
        for (Posto posto : restaurante.getPostos()) {
            result.put(posto.getDescricao(), 0);
        }
        Set<Integer> pedidosIds = new HashSet<>();
        for (Pedido pedido : restaurante.getPedidos()) {
            pedidosIds.add(pedido.getId());
        }
        for (Integer tarefaId : tarefaDAO.keySet()) {
            Tarefa tarefa = tarefaDAO.get(tarefaId);
            if (tarefa != null && pedidosIds.contains(tarefa.getPedido().getId())) {
                String tipoPosto = tarefa.getTipoPosto();
                if (result.containsKey(tipoPosto)) {
                    result.put(tipoPosto, result.get(tipoPosto) + 1);
                }
            }
        }

        return result;
    }
}