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
    IngredienteDAO ingredienteDAO = new IngredienteDAO();
    PedidoDAO pedidoDAO = new PedidoDAO();

    public int addTarefa(int postoId, Tarefa tarefa) throws Exception {

        String sqlTarefa = """
        INSERT INTO tarefa 
        (duracao, descricao, tipo_posto, estado, is_ultima, pedido_id, ingrediente_nome)
        VALUES (?, ?, ?, 'A_FAZER', ?, ?, ?)
    """;

        String sqlPostoTarefa = "INSERT INTO posto_tarefa (posto_id, tarefa_id, estado) VALUES (?, ?, 'A_FAZER')";

        try {
            Conexao.conexao.setAutoCommit(false);

            int tarefaId;
            try (PreparedStatement stm = Conexao.conexao.prepareStatement(sqlTarefa, Statement.RETURN_GENERATED_KEYS)) {
                stm.setInt(1, tarefa.getDuracao());
                stm.setString(2, tarefa.getDescricao());
                stm.setString(3, tarefa.getTipoPosto());
                stm.setBoolean(4, tarefa.isUltima());
                stm.setInt(5, tarefa.getPedido().getId());
                stm.setString(6, tarefa.getIngrediente() != null ? tarefa.getIngrediente().getNomeIngrediente() : null);
                stm.executeUpdate();

                try (ResultSet keys = stm.getGeneratedKeys()) {
                    if (keys.next()) {
                        tarefaId = keys.getInt(1);
                    } else {
                        throw new Exception("Não foi possível recuperar o ID da tarefa.");
                    }
                }
            }

            try (PreparedStatement stm = Conexao.conexao.prepareStatement(sqlPostoTarefa)) {
                stm.setInt(1, postoId);
                stm.setInt(2, tarefaId);
                stm.executeUpdate();
            }

            Conexao.conexao.commit();
            return tarefaId;

        } catch (SQLException e) {
            Conexao.conexao.rollback();
            throw new Exception("Erro ao adicionar tarefa ao posto: " + e.getMessage(), e);
        } finally {
            Conexao.conexao.setAutoCommit(true);
        }
    }


    public void comecarTarefa(int tarefaId) throws Exception {
        String sql = "UPDATE tarefa SET estado = 'EM_PROCESSAMENTO' WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, tarefaId);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao começar tarefa", e);
        }
    }


    public void adiarTarefa(int tarefaId) throws Exception {
        String sql = "UPDATE tarefa SET estado = 'EM_ESPERA' WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, tarefaId);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao adiar tarefa", e);
        }
    }

    public void resumirTarefa(int tarefaId) throws Exception {
        String sql = "UPDATE tarefa SET estado = 'A_FAZER' WHERE id = ? AND estado = 'EM_ESPERA'";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, tarefaId);
            int updated = stm.executeUpdate();
            if (updated == 0) {
                throw new Exception("Tarefa não está em EM_ESPERA ou não existe: " + tarefaId);
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao retomar tarefa", e);
        }
    }


    // Get tarefa by ID
    public Tarefa get(int id) throws Exception {
        String sql = "SELECT * FROM tarefa WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (!rs.next()) throw new Exception("Tarefa não encontrada.");
            return buildTarefa(rs);
        } catch (SQLException e) {
            throw new Exception("Erro ao obter Tarefa: " + e.getMessage(), e);
        }
    }


    public boolean existe(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id FROM tarefa WHERE id = ?")) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new Exception("Erro ao verificar Tarefa: " + e.getMessage(), e);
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

            Ingrediente ingrediente =
                    ingredienteDAO.get(rs.getString("ingrediente_nome"));
            if (ingrediente == null) {
                throw new Exception(
                        "Ingrediente não encontrado: " + rs.getString("ingrediente_nome")
                );
            }

            Pedido pedido =
                    pedidoDAO.get(rs.getInt("pedido_id"));
            if (pedido == null) {
                throw new Exception(
                        "Pedido não encontrado: " + rs.getInt("pedido_id")
                );
            }

            return new Tarefa(
                    rs.getInt("duracao"),
                    rs.getString("descricao"),
                    rs.getString("tipo_posto"),
                    ingrediente,
                    pedido,
                    estado,
                    rs.getBoolean("is_ultima")
            );

        } catch (SQLException e) {
            throw new Exception("Erro ao construir Tarefa a partir do ResultSet", e);
        }
    }

    public List<Tarefa> getByPostoAndEstado(int postoId, EstadoTarefa estado)
            throws Exception {

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                """
                SELECT *
                FROM tarefa
                WHERE posto_id = ?
                  AND estado = ?
                ORDER BY ordem
                """
        )) {
            stm.setInt(1, postoId);
            stm.setString(2, estado.name());

            ResultSet rs = stm.executeQuery();
            List<Tarefa> tarefas = new ArrayList<>();

            while (rs.next()) {
                tarefas.add(buildTarefa(rs));
            }
            return tarefas;
        }
    }

}
