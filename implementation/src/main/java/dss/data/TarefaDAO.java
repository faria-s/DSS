package dss.data;

import dss.buisness.SubTarefa.tarefa;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade tarefa.
 */
public class TarefaDAO {

  public int adicionar(int tempoExecMedio, String descricao, LocalDateTime horaInicio, LocalDateTime horaFim, String idPosto)
      throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO tarefa (tempo_exec_medio, descricao, hora_inicio, hora_fim, idPosto) VALUES (?, ?, ?, ?)",
        Statement.RETURN_GENERATED_KEYS)) {
      stm.setInt(1, tempoExecMedio);
      stm.setString(2, descricao);
      stm.setTimestamp(3, horaInicio != null ? Timestamp.valueOf(horaInicio) : null);
      stm.setTimestamp(4, horaFim != null ? Timestamp.valueOf(horaFim) : null);
      stm.executeUpdate();

      ResultSet keys = stm.getGeneratedKeys();
      if (keys.next()) {
        return keys.getInt(1);
      }
      return -1;
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar tarefa: " + e.getMessage());
    }
  }

  public void remover(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM tarefa WHERE id = ?")) {
      stm.setInt(1, id);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover tarefa: " + e.getMessage());
    }
  }

  public void atualizar(int id, int tempoExecMedio, String descricao, LocalDateTime horaInicio, LocalDateTime horaFim)
      throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "UPDATE tarefa SET tempo_exec_medio = ?, descricao = ?, hora_inicio = ?, hora_fim = ? WHERE id = ?")) {
      stm.setInt(1, tempoExecMedio);
      stm.setString(2, descricao);
      stm.setTimestamp(3, horaInicio != null ? Timestamp.valueOf(horaInicio) : null);
      stm.setTimestamp(4, horaFim != null ? Timestamp.valueOf(horaFim) : null);
      stm.setInt(5, id);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao atualizar tarefa: " + e.getMessage());
    }
  }

  public tarefa get(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM tarefa WHERE id = ?")) {
      stm.setInt(1, id);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        throw new Exception("Tarefa não encontrada.");
      }
      return buildTarefa(rs);
    } catch (SQLException e) {
      throw new Exception("Erro ao obter tarefa: " + e.getMessage());
    }
  }

  public boolean existe(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id FROM tarefa WHERE id = ?")) {
      stm.setInt(1, id);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar tarefa: " + e.getMessage());
    }
  }

  public List<Integer> getAllKeys() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id FROM tarefa WHERE tarefa_pai_id IS NULL")) {
      ResultSet rs = stm.executeQuery();
      List<Integer> keys = new ArrayList<>();
      while (rs.next()) {
        keys.add(rs.getInt("id"));
      }
      return keys;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter chaves: " + e.getMessage());
    }
  }

  public List<String> getTarefasPorPosto(int idPosto)  throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT t.descricao FROM tarefa t " +
        "JOIN posto_tarefa pt ON t.id = pt.tarefa_id " +
        "WHERE pt.posto_id = ?")) {
      stm.setInt(1, idPosto);
      ResultSet rs = stm.executeQuery();
      List<String> tarefas = new ArrayList<>();
      while (rs.next()) {
        tarefas.add(rs.getString("descricao"));
      }
      return tarefas;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter tarefas por posto: " + e.getMessage());
    }
  }


  private tarefa buildTarefa(ResultSet rs) throws SQLException {
    Timestamp horaInicioTs = rs.getTimestamp("hora_inicio");
    Timestamp horaFimTs = rs.getTimestamp("hora_fim");

    return new tarefa(
        rs.getInt("tempo_exec_medio"),
        rs.getString("descricao"),
        horaInicioTs != null ? horaInicioTs.toLocalDateTime() : null,
        horaFimTs != null ? horaFimTs.toLocalDateTime() : null,
        rs.getString("idPosto")
    );
  }
}
