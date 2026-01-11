package dss.data;

import dss.business.SubPedido.Ingrediente;
import dss.business.SubPedido.Pedido;
import dss.business.SubTarefa.EstadoTarefa;
import dss.business.SubTarefa.Tarefa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade Tarefa.
 */
public class TarefaDAO {

    public Tarefa get(int id) throws Exception {
        String sql = "SELECT * FROM tarefa WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (!rs.next()) {
                return null;
            }
            return buildTarefa(rs);
        } catch (SQLException e) {
            throw new Exception("Erro ao obter Tarefa: " + e.getMessage(), e);
        }
    }

    public int put(Integer id, Tarefa tarefa) throws Exception {
        if (tarefa == null) {
            throw new IllegalArgumentException("Tarefa não pode ser null");
        }

        String sql;
        if (id == null) {
            sql = """
                    INSERT INTO tarefa (duracao, descricao, tipo_posto, estado, is_ultima, pedido_id, ingrediente_nome)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                    """;
        } else {
            sql = """
                    UPDATE tarefa SET duracao = ?, descricao = ?, tipo_posto = ?, estado = ?, is_ultima = ?, pedido_id = ?, ingrediente_nome = ?
                    WHERE id = ?
                    """;
        }

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stm.setInt(1, tarefa.getDuracao());
            stm.setString(2, tarefa.getDescricao());
            stm.setString(3, tarefa.getTipoPosto());
            stm.setString(4, tarefa.getEstado().name());
            stm.setBoolean(5, tarefa.isUltima());
            stm.setInt(6, tarefa.getPedido().getId());
            stm.setString(7, tarefa.getIngrediente() != null ? tarefa.getIngrediente().getNomeIngrediente() : null);

            if (id != null) {
                stm.setInt(8, id);
            }

            stm.executeUpdate();

            if (id == null) {
                try (ResultSet keys = stm.getGeneratedKeys()) {
                    if (keys.next()) {
                        return keys.getInt(1);
                    }
                }
                return -1;
            }
            return id;
        } catch (SQLException e) {
            throw new Exception("Erro ao guardar Tarefa: " + e.getMessage(), e);
        }
    }

    public void remove(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "DELETE FROM tarefa WHERE id = ?")) {
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao remover Tarefa: " + e.getMessage(), e);
        }
    }

    public boolean containsKey(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id FROM tarefa WHERE id = ?")) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new Exception("Erro ao verificar Tarefa: " + e.getMessage(), e);
        }
    }

    public List<Integer> keySet() throws Exception {
        List<Integer> ids = new ArrayList<>();
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id FROM tarefa")) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("id"));
            }
            return ids;
        } catch (SQLException e) {
            throw new Exception("Erro ao obter IDs de tarefas: " + e.getMessage(), e);
        }
    }

    private Tarefa buildTarefa(ResultSet rs) throws Exception {
        try {
            EstadoTarefa estado;
            try {
                estado = EstadoTarefa.valueOf(rs.getString("estado"));
            } catch (IllegalArgumentException e) {
                throw new Exception("Estado inválido da tarefa: " + rs.getString("estado"));
            }

            String ingredienteNome = rs.getString("ingrediente_nome");
            Ingrediente ingrediente = null;
            if (ingredienteNome != null) {
                ingrediente = new Ingrediente(ingredienteNome);
            }

            int pedidoId = rs.getInt("pedido_id");
            Pedido pedido;
            try (PreparedStatement stmPed = Conexao.conexao.prepareStatement(
                    "SELECT * FROM pedido WHERE id = ?")) {
                stmPed.setInt(1, pedidoId);
                ResultSet rsPed = stmPed.executeQuery();
                if (!rsPed.next()) {
                    throw new Exception("Pedido não encontrado: " + pedidoId);
                }
                pedido = new Pedido(pedidoId);
                String nota = rsPed.getString("nota");
                if (nota != null) {
                    pedido.setNota(nota);
                }
            }

            return new Tarefa(
                    rs.getInt("duracao"),
                    rs.getString("descricao"),
                    rs.getString("tipo_posto"),
                    ingrediente,
                    pedido,
                    estado,
                    rs.getBoolean("is_ultima"));

        } catch (SQLException e) {
            throw new Exception("Erro ao construir Tarefa", e);
        }
    }
}
