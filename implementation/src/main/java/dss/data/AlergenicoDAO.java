package dss.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DAO para a entidade Alergenico.
 */
public class AlergenicoDAO {

  /**
   * Obtém a lista de nomes de alergénicos associados a um ingrediente.
   * 
   * @param ingredienteNome Nome do ingrediente
   * @return Lista de nomes de alergénicos
   */
  public List<String> getByIngrediente(String ingredienteNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT alergenico_nome FROM ingrediente_alergenico WHERE ingrediente_nome = ?")) {
      stm.setString(1, ingredienteNome);
      ResultSet rs = stm.executeQuery();
      List<String> alergenicos = new ArrayList<>();
      while (rs.next()) {
        alergenicos.add(rs.getString("alergenico_nome"));
      }
      return alergenicos;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter alergénicos: " + e.getMessage());
    }
  }

  /**
   * Obtém todos os alergénicos agrupados por ingrediente.
   * 
   * @return Mapa de ingrediente_nome -> lista de nomes de alergénicos
   */
  public Map<String, List<String>> getAll() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT ingrediente_nome, alergenico_nome FROM ingrediente_alergenico ORDER BY ingrediente_nome")) {
      ResultSet rs = stm.executeQuery();
      Map<String, List<String>> resultado = new HashMap<>();
      while (rs.next()) {
        String ingrediente = rs.getString("ingrediente_nome");
        String alergenico = rs.getString("alergenico_nome");
        resultado.computeIfAbsent(ingrediente, k -> new ArrayList<>()).add(alergenico);
      }
      return resultado;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter todos os alergénicos: " + e.getMessage());
    }
  }

  /**
   * Obtém todos os nomes únicos de alergénicos na base de dados.
   * 
   * @return Lista de nomes de alergénicos distintos
   */
  public List<String> getAllDistinctNames() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM alergenico ORDER BY nome")) {
      ResultSet rs = stm.executeQuery();
      List<String> nomes = new ArrayList<>();
      while (rs.next()) {
        nomes.add(rs.getString("nome"));
      }
      return nomes;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter nomes de alergénicos: " + e.getMessage());
    }
  }

  /**
   * Obtém todos os ingredientes que contêm um determinado alergénico.
   * 
   * @param alergenicoNome Nome do alergénico a procurar
   * @return Lista de nomes de ingredientes
   */
  public List<String> getIngredientesByAlergenico(String alergenicoNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT ingrediente_nome FROM ingrediente_alergenico WHERE alergenico_nome = ?")) {
      stm.setString(1, alergenicoNome);
      ResultSet rs = stm.executeQuery();
      List<String> ingredientes = new ArrayList<>();
      while (rs.next()) {
        ingredientes.add(rs.getString("ingrediente_nome"));
      }
      return ingredientes;
    } catch (SQLException e) {
      throw new Exception("Erro ao procurar ingredientes por alergénico: " + e.getMessage());
    }
  }
}
