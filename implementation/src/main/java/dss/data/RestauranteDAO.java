package dss.data;

import dss.business.SubAdministracao.Restaurante;
import dss.business.SubPedido.Pedido;
import dss.business.SubPedido.Produto;
import dss.business.SubTarefa.Posto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RestauranteDAO {

    public Restaurante get(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id, nome FROM restaurante WHERE id = ?")) {

            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                throw new Exception("Restaurante não encontrado.");
            }

            Restaurante restaurante = new Restaurante(
                    rs.getString("nome"),
                    rs.getInt("id")
            );

            // --- Carregar pedidos do restaurante ---
            try (PreparedStatement stmPedidos = Conexao.conexao.prepareStatement(
                    "SELECT p.id, p.nota, p.entrega, p.hora_inicio, p.hora_fim " +
                            "FROM pedido p " +
                            "JOIN restaurante_pedido rp ON p.id = rp.pedido_id " +
                            "WHERE rp.restaurante_id = ?")) {

                stmPedidos.setInt(1, id);
                ResultSet rsPedidos = stmPedidos.executeQuery();

                while (rsPedidos.next()) {
                    Timestamp tsInicio = rsPedidos.getTimestamp("hora_inicio");
                    Timestamp tsFim = rsPedidos.getTimestamp("hora_fim");

                    LocalDateTime horaInicio = tsInicio != null ? tsInicio.toLocalDateTime() : null;
                    LocalDateTime horaFim = tsFim != null ? tsFim.toLocalDateTime() : null;

                    Pedido pedido = new Pedido(
                            rsPedidos.getInt("id"),
                            rsPedidos.getString("nota"),
                            rsPedidos.getString("entrega"),
                            horaInicio,
                            horaFim
                    );

                    // --- Carregar produtos do pedido ---
                    try (PreparedStatement stmProdutos = Conexao.conexao.prepareStatement(
                            "SELECT produto_nome, quantidade, preco_unitario " +
                                    "FROM pedido_produto WHERE pedido_id = ?")) {

                        stmProdutos.setInt(1, pedido.getId());
                        ResultSet rsProdutos = stmProdutos.executeQuery();

                        while (rsProdutos.next()) {
                            String nomeProduto = rsProdutos.getString("produto_nome");
                            float preco = rsProdutos.getFloat("preco_unitario");
                            Produto produto = new Produto(nomeProduto, null, preco);
                            pedido.addProduto(produto);
                        }
                    }

                    restaurante.addPedido(pedido);
                }
            }

            // --- Carregar postos do restaurante ---
            try (PreparedStatement stmPostos = Conexao.conexao.prepareStatement(
                    "SELECT po.id, po.descricao " +
                            "FROM posto po " +
                            "JOIN restaurante_posto rp ON po.id = rp.posto_id " +
                            "WHERE rp.restaurante_id = ?")) {

                stmPostos.setInt(1, id);
                ResultSet rsPostos = stmPostos.executeQuery();

                while (rsPostos.next()) {
                    Posto posto = new Posto(rsPostos.getString("descricao"), rsPostos.getInt("id"));
                    restaurante.addPosto(posto);
                }
            }

            // --- Carregar stock do restaurante (simplificado) ---
            for (Posto posto : restaurante.getPostos()) {
                try (PreparedStatement stmStock = Conexao.conexao.prepareStatement(
                        "SELECT ingrediente_nome, quantidade FROM posto_stock WHERE posto_id = ?")) {

                    stmStock.setInt(1, posto.getId());
                    ResultSet rsStock = stmStock.executeQuery();

                    while (rsStock.next()) {
                        restaurante.getStock().put(
                                rsStock.getString("ingrediente_nome"),
                                rsStock.getInt("quantidade")
                        );
                    }
                }
            }

            return restaurante;

        } catch (SQLException e) {
            throw new Exception("Erro ao obter restaurante: " + e.getMessage(), e);
        }
    }

    public List<Restaurante> getAll() throws Exception {
        List<Restaurante> restaurantes = new ArrayList<>();

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id, nome FROM restaurante")) {

            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                restaurantes.add(get(rs.getInt("id"))); // reutiliza o get(int id) para carregar tudo
            }

        } catch (SQLException e) {
            throw new Exception("Erro ao obter restaurantes: " + e.getMessage(), e);
        }

        return restaurantes;
    }

    /**
     * Verifica se um restaurante existe.
     */
    public boolean existe(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT 1 FROM restaurante WHERE id = ?")) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new Exception("Erro ao verificar existência de restaurante: " + e.getMessage());
        }
    }

    public int getNumeroTarefasPorRestaurante(int idRestaurante) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT COUNT(*) AS total FROM Tarefa WHERE restaurante_id = ?")) {
            stm.setInt(1, idRestaurante);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            } else {
                throw new Exception("Erro ao obter número de tarefas.");
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter número de tarefas: " + e.getMessage());
        }
    }

    public int getNumeroPedidosPorRestaurante(int idRestaurante) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT COUNT(*) AS total FROM pedido WHERE restaurante_id = ?")) {
            stm.setInt(1, idRestaurante);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            } else {
                throw new Exception("Erro ao obter número de pedidos.");
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter número de pedidos: " + e.getMessage());
        }
    }

    public List<Integer> getPedidosPorPostoIds(int idRestaurante) {
        List<Integer> pedidoIds = new ArrayList<>();
        String sql = "SELECT p.id FROM pedido p " +
                     "JOIN Posto po ON p.posto_id = po.id " +
                     "WHERE po.restaurante_id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, idRestaurante);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                pedidoIds.add(rs.getInt("id"));
            }
        } catch (SQLException e) {
            // Handle exception or rethrow
        }
        return pedidoIds;
    }

    public String getPostoNomePorId(Integer postoId) {
        String sql = "SELECT descricao FROM Posto WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, postoId);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getString("descricao");
            }
        } catch (SQLException e) {
            // Handle exception or rethrow
        }
        return null;
    }

    public int getNumeroPedidosPorPosto(int idRestaurante, Integer postoId) {
        String sql = "SELECT COUNT(*) AS total FROM pedido p " +
                     "JOIN Posto po ON p.posto_id = po.id " +
                     "WHERE po.restaurante_id = ? AND po.id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, idRestaurante);
            stm.setInt(2, postoId);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            } else {
                throw new Exception("Erro ao obter número de pedidos por Posto.");
            }
        } catch (SQLException e) {
            // Handle exception or rethrow
        } catch (Exception e) {
            // Handle exception or rethrow
        }
        return 0;
    }

    /**
     * Obtém todos os IDs (chaves primárias) dos restaurantes.
     */
    public List<Integer> getAllKeys() throws Exception {
        List<Integer> ids = new ArrayList<>();

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id FROM restaurante")) {

            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("id"));
            }

            return ids;

        } catch (SQLException e) {
            throw new Exception("Erro ao obter IDs dos restaurantes: " + e.getMessage());
        }
    }
}
