package dss.data;

import dss.buisness.SubTarefa.funcionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade funcionario.
 */
public class FuncionarioDAO {

  /**
   * Adiciona um funcionário e retorna o ID gerado.
   */
  public int adicionar(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO funcionario (nome) VALUES (?)",
        Statement.RETURN_GENERATED_KEYS)) {
      stm.setString(1, nome);
      stm.executeUpdate();
      ResultSet keys = stm.getGeneratedKeys();
      if (keys.next()) {
        return keys.getInt(1);
      }
      return -1;
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar funcionário: " + e.getMessage());
    }
  }

  /**
   * Remove um funcionário pelo ID.
   */
  public void remover(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM funcionario WHERE id = ?")) {
      stm.setInt(1, id);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover funcionário: " + e.getMessage());
    }
  }

  /**
   * Obtém um funcionário pelo ID.
   */
  public funcionario get(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM funcionario WHERE id = ?")) {
      stm.setInt(1, id);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        throw new Exception("Funcionário não encontrado.");
      }
      funcionario f = new funcionario(rs.getString("nome"));
      f.setId(id);
      return f;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter funcionário: " + e.getMessage());
    }
  }

  /**
   * Procura funcionários pelo nome.
   */
  public List<funcionario> getByNome(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM funcionario WHERE nome = ?")) {
      stm.setString(1, nome);
      ResultSet rs = stm.executeQuery();
      List<funcionario> funcionarios = new ArrayList<>();
      while (rs.next()) {
        funcionario f = new funcionario(rs.getString("nome"));
        f.setId(rs.getInt("id"));
        funcionarios.add(f);
      }
      return funcionarios;
    } catch (SQLException e) {
      throw new Exception("Erro ao procurar funcionários: " + e.getMessage());
    }
  }

  /**
   * Verifica se um funcionário existe pelo ID.
   */
  public boolean existe(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id FROM funcionario WHERE id = ?")) {
      stm.setInt(1, id);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar funcionário: " + e.getMessage());
    }
  }

  /**
   * Obtém resumo de todos os funcionários: Map de id → nome.
   */
  public java.util.Map<Integer, String> getAllSummary() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id, nome FROM funcionario ORDER BY nome")) {
      ResultSet rs = stm.executeQuery();
      java.util.Map<Integer, String> summary = new java.util.LinkedHashMap<>();
      while (rs.next()) {
        summary.put(rs.getInt("id"), rs.getString("nome"));
      }
      return summary;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter funcionários: " + e.getMessage());
    }
  }

  /**
   * Obtém lista de nomes de todos os funcionários.
   */
  public List<String> getAllNomes() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM funcionario ORDER BY nome")) {
      ResultSet rs = stm.executeQuery();
      List<String> nomes = new ArrayList<>();
      while (rs.next()) {
        nomes.add(rs.getString("nome"));
      }
      return nomes;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter nomes: " + e.getMessage());
    }
  }

  /**
   * Conta o número de funcionários.
   */
  public int count() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT COUNT(*) FROM funcionario")) {
      ResultSet rs = stm.executeQuery();
      if (rs.next()) {
        return rs.getInt(1);
      }
      return 0;
    } catch (SQLException e) {
      throw new Exception("Erro ao contar funcionários: " + e.getMessage());
    }
  }
}
