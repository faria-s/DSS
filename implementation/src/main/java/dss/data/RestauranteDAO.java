package dss.data;

import dss.buisness.SubAdministracao.Restaurante;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RestauranteDAO {

    /**
     * Adiciona um novo restaurante.
     */
    public void adicionar(String nome) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "INSERT INTO restaurante (nome) VALUES (?)")) {
            stm.setString(1, nome);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao adicionar restaurante: " + e.getMessage());
        }
    }

    /**
     * Obtém um restaurante pelo ID.
     */
    public Restaurante get(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT * FROM restaurante WHERE id = ?")) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (!rs.next()) {
                throw new Exception("Restaurante não encontrado.");
            }
            return new Restaurante(rs.getInt("id"), rs.getString("nome"), rs.getString("administrador"));
        } catch (SQLException e) {
            throw new Exception("Erro ao obter restaurante: " + e.getMessage());
        }
    }

    /**
     * Obtém todos os restaurantes.
     */
    public List<Restaurante> getAll() throws Exception {
        List<Restaurante> restaurantes = new ArrayList<>();
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT * FROM restaurante")) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                restaurantes.add(new Restaurante(rs.getInt("id"), rs.getString("nome"), rs.getString("administrador")));
            }
            return restaurantes;
        } catch (SQLException e) {
            throw new Exception("Erro ao obter restaurantes: " + e.getMessage());
        }
    }

    /**
     * Atualiza o nome de um restaurante.
     */
    public void atualizar(int id, String nome) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "UPDATE restaurante SET nome = ? WHERE id = ?")) {
            stm.setString(1, nome);
            stm.setInt(2, id);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao atualizar restaurante: " + e.getMessage());
        }
    }

    /**
     * Remove um restaurante.
     */
    public void remover(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "DELETE FROM restaurante WHERE id = ?")) {
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao remover restaurante: " + e.getMessage());
        }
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
                "SELECT COUNT(*) AS total FROM tarefa WHERE restaurante_id = ?")) {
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
                     "JOIN posto po ON p.posto_id = po.id " +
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
        String sql = "SELECT descricao FROM posto WHERE id = ?";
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
                     "JOIN posto po ON p.posto_id = po.id " +
                     "WHERE po.restaurante_id = ? AND po.id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, idRestaurante);
            stm.setInt(2, postoId);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            } else {
                throw new Exception("Erro ao obter número de pedidos por posto.");
            }
        } catch (SQLException e) {
            // Handle exception or rethrow
        } catch (Exception e) {
            // Handle exception or rethrow
        }
        return 0;
    }
}
