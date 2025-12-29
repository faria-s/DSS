package dss.data;

import dss.buisness.SubPedido.Ingrediente;
import dss.buisness.SubPedido.OpcoesIngrediente;
import dss.buisness.SubPedido.OpcoesProduto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OpcoesProdutoDAO {

  public void adicionar(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO opcoes_produto (nome) VALUES (?)")) {
      stm.setString(1, nome);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar opção de produto: " + e.getMessage());
    }
  }

  public void remover(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM opcoes_produto WHERE nome = ?")) {
      stm.setString(1, nome);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover opção de produto: " + e.getMessage());
    }
  }

  public OpcoesProduto get(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM opcoes_produto WHERE nome = ?")) {
      stm.setString(1, nome);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        throw new Exception("Opção de produto não encontrada.");
      }
      List<OpcoesIngrediente> ingredientes = carregarIngredientes(nome);
      return new OpcoesProduto(rs.getString("nome"), ingredientes);
    } catch (SQLException e) {
      throw new Exception("Erro ao obter opção de produto: " + e.getMessage());
    }
  }

    private List<OpcoesIngrediente> carregarIngredientes(String nomeProduto) throws SQLException {
        List<OpcoesIngrediente> ingredientes = new ArrayList<>();
        String sql = """
            SELECT i.nome
            FROM ingrediente i
            JOIN opcoes_produto_ingrediente opi ON i.nome = opi.ingrediente_nome
            WHERE opi.opcoes_produto_nome = ?
    """;
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setString(1, nomeProduto);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                String nomeIngrediente = rs.getString("nome");
                List<String> alergenicos = carregarAlergenicos(nomeIngrediente);  // pass name
                Ingrediente ing = new Ingrediente(
                        nomeIngrediente,
                        "Padrão",      // or some default confecao value
                        alergenicos
                );
                List<String> opcoesConfecao = carregarOpcoesConfecao(nomeProduto, nomeIngrediente);  // pass name
                ingredientes.add(new OpcoesIngrediente(ing, opcoesConfecao));
            }
        }
        return ingredientes;
    }

    private List<String> carregarAlergenicos(String nomeIngrediente) throws SQLException {
        List<String> alergenicos = new ArrayList<>();
        String sql = "SELECT alergenico_nome FROM ingrediente_alergenico WHERE ingrediente_nome = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setString(1, nomeIngrediente);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                alergenicos.add(rs.getString("alergenico_nome"));
            }
        }
        return alergenicos;
    }

    private List<String> carregarOpcoesConfecao(String nomeProduto, String nomeIngrediente) throws SQLException {
        List<String> opcoes = new ArrayList<>();
        String sql = "SELECT opcao FROM ingrediente_opcao_confecao WHERE ingrediente_nome = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setString(1, nomeIngrediente);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                opcoes.add(rs.getString("opcao"));
            }
        }
        return opcoes;
    }

  public boolean existe(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM opcoes_produto WHERE nome = ?")) {
      stm.setString(1, nome);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar opção de produto: " + e.getMessage());
    }
  }

  public List<String> getAllKeys() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM opcoes_produto")) {
      ResultSet rs = stm.executeQuery();
      List<String> keys = new ArrayList<>();
      while (rs.next()) {
        keys.add(rs.getString("nome"));
      }
      return keys;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter chaves: " + e.getMessage());
    }
  }
}
