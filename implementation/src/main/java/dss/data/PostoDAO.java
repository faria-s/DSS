package dss.data;

import dss.business.SubTarefa.EstadoTarefa;
import dss.business.SubTarefa.Posto;
import dss.business.SubTarefa.Tarefa;

import java.sql.*;
import java.util.*;

/**
 * DAO para a entidade Posto.
 */
public class PostoDAO {
  private TarefaDAO tarefaDAO = new TarefaDAO();


    public int getPostoPorTipo(String tipoPosto) throws Exception {
        List<Integer> postosIds = new ArrayList<>();

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id FROM posto WHERE descricao = ?"
        )) {
            stm.setString(1, tipoPosto);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                postosIds.add(rs.getInt("id"));
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter postos por tipo: " + tipoPosto, e);
        }

        if (postosIds.isEmpty()) {
            return -1;
        }

        // choose random posto
        int randomIndex = new Random().nextInt(postosIds.size());
        int postoId = postosIds.get(randomIndex);

        return postoId;
    }


    public Posto get(int postoId) throws Exception {

        Posto posto = getPostoBase(postoId);

        Queue<Tarefa> emEspera = new LinkedList<>(
                tarefaDAO.getByPostoAndEstado(postoId, EstadoTarefa.EM_ESPERA)
        );

        Queue<Tarefa> aFazer = new LinkedList<>(
                tarefaDAO.getByPostoAndEstado(postoId, EstadoTarefa.A_FAZER)
        );

        List<Tarefa> emProc =
                tarefaDAO.getByPostoAndEstado(postoId, EstadoTarefa.EM_PROCESSAMENTO);

        Tarefa aRealizar = emProc.isEmpty() ? null : emProc.get(0);

        posto.setEmEspera(emEspera);
        posto.setAFazer(aFazer);
        posto.setARealizar(aRealizar);

        return posto;
    }

    private Posto getPostoBase(int postoId) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id, descricao FROM posto WHERE id = ?"
        )) {
            stm.setInt(1, postoId);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                throw new Exception("Posto não encontrado: " + postoId);
            }

            return new Posto(
                    rs.getString("descricao"),
                    rs.getInt("id")
            );
        } catch (SQLException e) {
            throw new Exception("Erro ao obter posto base", e);
        }
    }


    /**
   * Verifica se um Posto existe.
   */
  public boolean existe(int id) throws Exception {
      try (PreparedStatement stm = Conexao.conexao.prepareStatement(
              "SELECT id FROM posto WHERE id = ?")) {

          stm.setInt(1, id);
          ResultSet rs = stm.executeQuery();
          return rs.next();

      } catch (SQLException e) {
          throw new Exception("Erro ao verificar posto: " + e.getMessage(), e);
      }
  }


    public void addTarefa(int postoId, Tarefa t) throws Exception {
        Conexao.conexao.setAutoCommit(false);
        try {
            int tarefaId = tarefaDAO.addTarefa(postoId, t);

            try (PreparedStatement check = Conexao.conexao.prepareStatement(
                    "SELECT 1 FROM posto_tarefa WHERE posto_id = ? AND tarefa_id = ?")) {
                check.setInt(1, postoId);
                check.setInt(2, tarefaId);
                ResultSet rs = check.executeQuery();
                if (!rs.next()) {
                    // insert only if link does not exist
                    try (PreparedStatement stmLink = Conexao.conexao.prepareStatement(
                            "INSERT INTO posto_tarefa (posto_id, tarefa_id, estado) VALUES (?, ?, 'A_FAZER')")) {
                        stmLink.setInt(1, postoId);
                        stmLink.setInt(2, tarefaId);
                        stmLink.executeUpdate();
                    }
                }
            }

            Conexao.conexao.commit();
        } catch (SQLException e) {
            Conexao.conexao.rollback();
            throw new Exception("Erro ao adicionar tarefa ao posto: " + e.getMessage(), e);
        } finally {
            Conexao.conexao.setAutoCommit(true);
        }
    }

    public void terminarTarefa(int postoId, int tarefaId) throws Exception {
        try {
            Conexao.conexao.setAutoCommit(false);

            PreparedStatement selectTarefa = Conexao.conexao.prepareStatement(
                    "SELECT pedido_id, is_ultima FROM tarefa WHERE id = ?"
            );
            selectTarefa.setInt(1, tarefaId);
            ResultSet rs = selectTarefa.executeQuery();
            if (!rs.next()) {
                throw new Exception("Tarefa não encontrada: " + tarefaId);
            }
            int pedidoId = rs.getInt("pedido_id");
            boolean isUltima = rs.getBoolean("is_ultima");

            PreparedStatement updateTarefa = Conexao.conexao.prepareStatement(
                    "UPDATE tarefa SET estado = 'CONCLUIDA' WHERE id = ?"
            );
            updateTarefa.setInt(1, tarefaId);
            updateTarefa.executeUpdate();

            PreparedStatement deletePostoTarefa = Conexao.conexao.prepareStatement(
                    "DELETE FROM posto_tarefa WHERE posto_id = ? AND tarefa_id = ?"
            );
            deletePostoTarefa.setInt(1, postoId);
            deletePostoTarefa.setInt(2, tarefaId);
            deletePostoTarefa.executeUpdate();

            if (isUltima) {
                PreparedStatement updatePedido = Conexao.conexao.prepareStatement(
                        "UPDATE pedido SET hora_fim = CURRENT_TIMESTAMP WHERE id = ?"
                );
                updatePedido.setInt(1, pedidoId);
                updatePedido.executeUpdate();
            }

            Conexao.conexao.commit();
        } catch (SQLException e) {
            Conexao.conexao.rollback();
            throw new Exception("Erro ao terminar tarefa: " + e.getMessage(), e);
        } finally {
            Conexao.conexao.setAutoCommit(true);
        }
    }

    public void realizarTarefa(int postoId, int tarefaId) throws Exception {
        try {
            Conexao.conexao.setAutoCommit(false);

            // Get ingrediente of tarefa
            PreparedStatement getIngrediente = Conexao.conexao.prepareStatement(
                    "SELECT ingrediente_nome FROM tarefa WHERE id = ?"
            );
            getIngrediente.setInt(1, tarefaId);
            ResultSet rs = getIngrediente.executeQuery();

            if (!rs.next()) {
                throw new Exception("Tarefa não encontrada: " + tarefaId);
            }

            String ingrediente = rs.getString("ingrediente_nome");

            // If tarefa has no ingrediente (e.g. Entrega), start directly
            if (ingrediente == null) {
                tarefaDAO.comecarTarefa(tarefaId);
                Conexao.conexao.commit();
                return;
            }

            // Check stock
            PreparedStatement checkStock = Conexao.conexao.prepareStatement(
                    """
                    SELECT quantidade
                    FROM posto_stock
                    WHERE posto_id = ? AND ingrediente_nome = ?
                    FOR UPDATE
                    """
            );
            checkStock.setInt(1, postoId);
            checkStock.setString(2, ingrediente);

            ResultSet rsStock = checkStock.executeQuery();

            if (!rsStock.next() || rsStock.getInt("quantidade") <= 0) {
                tarefaDAO.adiarTarefa(tarefaId);
            } else {
                // Has stock → consume 1 unit and start tarefa
                PreparedStatement updateStock = Conexao.conexao.prepareStatement(
                        """
                        UPDATE posto_stock
                        SET quantidade = quantidade - 1
                        WHERE posto_id = ? AND ingrediente_nome = ?
                        """
                );
                updateStock.setInt(1, postoId);
                updateStock.setString(2, ingrediente);
                updateStock.executeUpdate();

                tarefaDAO.comecarTarefa(tarefaId);
            }

            Conexao.conexao.commit();

        } catch (SQLException e) {
            Conexao.conexao.rollback();
            throw new Exception("Erro ao tentar começar tarefa", e);
        } finally {
            Conexao.conexao.setAutoCommit(true);
        }
    }

    public List<Integer> getTarefasAFazer(int postoId) throws SQLException {
        return getTarefasIdsPorEstado(postoId, "A_FAZER");
    }

    public List<Integer> getTarefasEmEspera(int postoId) throws SQLException {
        return getTarefasIdsPorEstado(postoId, "EM_ESPERA");
    }

    private List<Integer> getTarefasIdsPorEstado(int postoId, String estado) throws SQLException {
        String sql = "SELECT tarefa_id FROM posto_tarefa " +
                "WHERE posto_id = ? AND estado = ? " +
                "ORDER BY tarefa_id ASC"; // smaller IDs first

        try (PreparedStatement stmt = Conexao.conexao.prepareStatement(sql)) {
            stmt.setInt(1, postoId);
            stmt.setString(2, estado);

            try (ResultSet rs = stmt.executeQuery()) {
                List<Integer> tarefaIds = new ArrayList<>();
                while (rs.next()) {
                    tarefaIds.add(rs.getInt("tarefa_id"));
                }
                return tarefaIds;
            }
        }
    }

}
