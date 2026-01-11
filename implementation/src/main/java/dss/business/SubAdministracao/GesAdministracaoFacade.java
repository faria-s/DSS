package dss.business.SubAdministracao;

import dss.data.Conexao;
import dss.data.RestauranteDAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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

            Map<String, Integer> pedidosPorPosto = countPedidosPorPosto(idRestaurante);
            for (Map.Entry<String, Integer> e : pedidosPorPosto.entrySet()) {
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

    private int countTarefasRealizadas(int idRestaurante) throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM tarefa t " +
                "JOIN posto_tarefa pt ON t.id = pt.tarefa_id " +
                "JOIN restaurante_posto rp ON pt.posto_id = rp.posto_id " +
                "WHERE rp.restaurante_id = ? AND t.estado = 'CONCLUIDA'";

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, idRestaurante);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
            return 0;
        }
    }

    private int countPedidosRealizados(int idRestaurante) throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM pedido p " +
                "JOIN restaurante_pedido rp ON p.id = rp.pedido_id " +
                "WHERE rp.restaurante_id = ?";

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, idRestaurante);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
            return 0;
        }
    }

    private Map<String, Integer> countPedidosPorPosto(int idRestaurante) throws SQLException {
        Map<String, Integer> result = new LinkedHashMap<>();

        String sql = "SELECT po.descricao, COUNT(pt.tarefa_id) AS total " +
                "FROM posto po " +
                "JOIN restaurante_posto rp ON po.id = rp.posto_id " +
                "LEFT JOIN posto_tarefa pt ON po.id = pt.posto_id " +
                "WHERE rp.restaurante_id = ? " +
                "GROUP BY po.id, po.descricao";

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, idRestaurante);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                result.put(rs.getString("descricao"), rs.getInt("total"));
            }
        }

        return result;
    }
}