package dss.data;

import dss.buisness.SubPedido.Ingrediente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade Ingrediente.
 */
public class IngredienteDAO {

  private final AlergenicoDAO alergenicoDAO = new AlergenicoDAO();

  /**
   * Obtém um ingrediente pelo seu nome.
   * 
   * @param nome Nome do ingrediente
   * @return Ingrediente ou null se não encontrado
   */
  public Ingrediente get(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM ingrediente WHERE nome = ?")) {
      stm.setString(1, nome);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        return null;
      }
      List<String> alergenicos = alergenicoDAO.getByIngrediente(nome);
      return new Ingrediente(nome, alergenicos);
    } catch (SQLException e) {
      throw new Exception("Erro ao obter ingrediente: " + e.getMessage());
    }
  }

  /**
   * Obtém as opções de confeção para um ingrediente.
   * 
   * @param ingredienteNome Nome do ingrediente
   * @return Lista de opções de confeção
   */
  public List<String> getOpcoesConfecao(String ingredienteNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT opcao FROM ingrediente_opcao_confecao WHERE ingrediente_nome = ?")) {
      stm.setString(1, ingredienteNome);
      ResultSet rs = stm.executeQuery();
      List<String> opcoes = new ArrayList<>();
      while (rs.next()) {
        opcoes.add(rs.getString("opcao"));
      }
      return opcoes;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter opções de confeção: " + e.getMessage());
    }
  }

  /**
   * Obtém todos os ingredientes.
   * 
   * @return Lista de todos os ingredientes
   */
  public List<Ingrediente> getAll() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM ingrediente")) {
      ResultSet rs = stm.executeQuery();
      List<Ingrediente> ingredientes = new ArrayList<>();
      while (rs.next()) {
        String nome = rs.getString("nome");
        List<String> alergenicos = alergenicoDAO.getByIngrediente(nome);
        ingredientes.add(new Ingrediente(nome, alergenicos));
      }
      return ingredientes;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter todos os ingredientes: " + e.getMessage());
    }
  }

  /**
   * Obtém todos os nomes de ingredientes.
   * 
   * @return Lista de nomes de ingredientes
   */
  public List<String> getAllNomes() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM ingrediente ORDER BY nome")) {
      ResultSet rs = stm.executeQuery();
      List<String> nomes = new ArrayList<>();
      while (rs.next()) {
        nomes.add(rs.getString("nome"));
      }
      return nomes;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter nomes de ingredientes: " + e.getMessage());
    }
  }

  /**
   * Verifica se um ingrediente existe.
   * 
   * @param nome Nome do ingrediente
   * @return true se existe, false caso contrário
   */
  public boolean existe(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM ingrediente WHERE nome = ?")) {
      stm.setString(1, nome);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar ingrediente: " + e.getMessage());
    }
  }
}
