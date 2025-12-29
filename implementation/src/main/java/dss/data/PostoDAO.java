package dss.data;

import dss.buisness.SubTarefa.funcionario;
import dss.buisness.SubTarefa.posto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade posto.
 */
public class PostoDAO {
  private FuncionarioDAO funcionarioDAO = new FuncionarioDAO();

  /**
   * Adiciona um posto com funcionário opcional.
   */
  public void adicionar(String descricao, Integer funcionarioId) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO posto (descricao, funcionario_id) VALUES (?, ?)")) {
      stm.setString(1, descricao);
      if (funcionarioId != null) {
        stm.setInt(2, funcionarioId);
      } else {
        stm.setNull(2, Types.INTEGER);
      }
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar posto: " + e.getMessage());
    }
  }

  /**
   * Remove um posto.
   */
  public void remover(String descricao) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM posto WHERE descricao = ?")) {
      stm.setString(1, descricao);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover posto: " + e.getMessage());
    }
  }

  /**
   * Atribui um funcionário a um posto.
   */
  public void atribuirFuncionario(String descricao, Integer funcionarioId) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "UPDATE posto SET funcionario_id = ? WHERE descricao = ?")) {
      if (funcionarioId != null) {
        stm.setInt(1, funcionarioId);
      } else {
        stm.setNull(1, Types.INTEGER);
      }
      stm.setString(2, descricao);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao atribuir funcionário: " + e.getMessage());
    }
  }

  /**
   * Obtém um posto.
   */
  public posto get(String descricao) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM posto WHERE descricao = ?")) {
      stm.setString(1, descricao);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        throw new Exception("Posto não encontrado.");
      }
      int funcId = rs.getInt("funcionario_id");
      funcionario func = null;
      if (!rs.wasNull() && funcionarioDAO.existe(funcId)) {
        func = funcionarioDAO.get(funcId);
      }
      return new posto(rs.getString("descricao"), func);
    } catch (SQLException e) {
      throw new Exception("Erro ao obter posto: " + e.getMessage());
    }
  }

  /**
   * Verifica se um posto existe.
   */
  public boolean existe(String descricao) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT descricao FROM posto WHERE descricao = ?")) {
      stm.setString(1, descricao);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar posto: " + e.getMessage());
    }
  }

  /**
   * Obtém todas as descrições de postos.
   */
  public List<String> getAllKeys() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT descricao FROM posto")) {
      ResultSet rs = stm.executeQuery();
      List<String> keys = new ArrayList<>();
      while (rs.next()) {
        keys.add(rs.getString("descricao"));
      }
      return keys;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter chaves: " + e.getMessage());
    }
  }
}
