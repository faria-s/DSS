package dss.data;

import dss.business.SubAdministracao.Restaurante;
import dss.business.SubPedido.Pedido;
import dss.business.SubPedido.Produto;
import dss.business.SubTarefa.Posto;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade Restaurante.
 */
public class RestauranteDAO {

    /**
     * Obtém um restaurante pelo ID com todos os dados relacionados.
     */
    public Restaurante get(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id, nome FROM restaurante WHERE id = ?")) {

            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                return null;
            }

            Restaurante restaurante = new Restaurante(
                    rs.getString("nome"),
                    rs.getInt("id"));

            carregarPedidos(restaurante, id);
            carregarPostos(restaurante, id);
            carregarStock(restaurante);

            return restaurante;

        } catch (SQLException e) {
            throw new Exception("Erro ao obter restaurante: " + e.getMessage(), e);
        }
    }

    /**
     * Insere ou atualiza um restaurante.
     */
    public void put(Integer id, Restaurante restaurante) throws Exception {
        if (restaurante == null) {
            throw new IllegalArgumentException("Restaurante não pode ser null");
        }
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        String sql = """
                INSERT INTO restaurante (id, nome)
                VALUES (?, ?)
                ON DUPLICATE KEY UPDATE
                  nome = VALUES(nome)
                """;

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            stm.setString(2, restaurante.getNome());
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao guardar restaurante: " + e.getMessage(), e);
        }
    }

    /**
     * Remove um restaurante.
     */
    public void remove(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "DELETE FROM restaurante WHERE id = ?")) {
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao remover restaurante: " + e.getMessage(), e);
        }
    }

    /**
     * Verifica se um restaurante existe.
     */
    public boolean containsKey(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT 1 FROM restaurante WHERE id = ?")) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new Exception("Erro ao verificar restaurante: " + e.getMessage(), e);
        }
    }

    /**
     * Obtém todos os IDs de restaurantes.
     */
    public List<Integer> keySet() throws Exception {
        List<Integer> ids = new ArrayList<>();
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id FROM restaurante")) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("id"));
            }
            return ids;
        } catch (SQLException e) {
            throw new Exception("Erro ao obter IDs de restaurantes: " + e.getMessage(), e);
        }
    }

    private void carregarPedidos(Restaurante restaurante, int id) throws SQLException {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT p.id, p.nota, p.entrega, p.hora_inicio, p.hora_fim " +
                        "FROM pedido p JOIN restaurante_pedido rp ON p.id = rp.pedido_id " +
                        "WHERE rp.restaurante_id = ?")) {

            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Timestamp tsInicio = rs.getTimestamp("hora_inicio");
                Timestamp tsFim = rs.getTimestamp("hora_fim");

                LocalDateTime horaInicio = tsInicio != null ? tsInicio.toLocalDateTime() : null;
                LocalDateTime horaFim = tsFim != null ? tsFim.toLocalDateTime() : null;

                Pedido pedido = new Pedido(
                        rs.getInt("id"),
                        rs.getString("nota"),
                        rs.getString("entrega"),
                        horaInicio,
                        horaFim);

                carregarProdutosPedido(pedido);
                restaurante.addPedido(pedido);
            }
        }
    }

    private void carregarProdutosPedido(Pedido pedido) throws SQLException {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT produto_nome, quantidade, preco_unitario FROM pedido_produto WHERE pedido_id = ?")) {

            stm.setInt(1, pedido.getId());
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                String nome = rs.getString("produto_nome");
                float preco = rs.getFloat("preco_unitario");
                Produto produto = new Produto(nome, null, preco);
                pedido.addProduto(produto);
            }
        }
    }

    private void carregarPostos(Restaurante restaurante, int id) throws SQLException {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT po.id, po.descricao FROM posto po " +
                        "JOIN restaurante_posto rp ON po.id = rp.posto_id " +
                        "WHERE rp.restaurante_id = ?")) {

            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Posto posto = new Posto(rs.getString("descricao"), rs.getInt("id"));
                restaurante.addPosto(posto);
            }
        }
    }

    private void carregarStock(Restaurante restaurante) throws SQLException {
        for (Posto posto : restaurante.getPostos()) {
            try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                    "SELECT ingrediente_nome, quantidade FROM posto_stock WHERE posto_id = ?")) {

                stm.setInt(1, posto.getId());
                ResultSet rs = stm.executeQuery();

                while (rs.next()) {
                    restaurante.getStock().put(
                            rs.getString("ingrediente_nome"),
                            rs.getInt("quantidade"));
                }
            }
        }
    }
}
