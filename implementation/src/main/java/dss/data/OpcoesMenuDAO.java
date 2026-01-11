package dss.data;

import dss.business.SubPedido.Ingrediente;
import dss.business.SubPedido.OpcoesIngrediente;
import dss.business.SubPedido.OpcoesProduto;
import dss.business.SubPedido.OpcoesMenu;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OpcoesMenuDAO {

  public OpcoesMenu get(String pratoPrincipalNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM opcoes_menu WHERE prato_principal_nome = ?")) {
      stm.setString(1, pratoPrincipalNome);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        throw new Exception("Opção de menu não encontrada.");
      }
      OpcoesProduto pratoPrincipal = getOpcoesProduto(pratoPrincipalNome);
      Map<String, OpcoesProduto> acompanhamento = carregarAcompanhamento(pratoPrincipalNome);
      Map<String, OpcoesProduto> bebida = carregarBebida(pratoPrincipalNome);
      return new OpcoesMenu(pratoPrincipal, acompanhamento, bebida);
    } catch (SQLException e) {
      throw new Exception("Erro ao obter opção de menu: " + e.getMessage());
    }
  }

  public boolean containsKey(String pratoPrincipalNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT prato_principal_nome FROM opcoes_menu WHERE prato_principal_nome = ?")) {
      stm.setString(1, pratoPrincipalNome);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar opção de menu: " + e.getMessage());
    }
  }

  public List<String> keySet() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT prato_principal_nome FROM opcoes_menu")) {
      ResultSet rs = stm.executeQuery();
      List<String> keys = new ArrayList<>();
      while (rs.next()) {
        keys.add(rs.getString("prato_principal_nome"));
      }
      return keys;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter chaves: " + e.getMessage());
    }
  }

  private Map<String, OpcoesProduto> carregarAcompanhamento(String menuNome) throws Exception {
    Map<String, OpcoesProduto> acompanhamento = new HashMap<>();
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT opcoes_produto_nome FROM opcoes_menu_acompanhamento WHERE opcoes_menu_nome = ?")) {
      stm.setString(1, menuNome);
      ResultSet rs = stm.executeQuery();
      while (rs.next()) {
        String nome = rs.getString("opcoes_produto_nome");
        if (existeOpcoesProduto(nome)) {
          acompanhamento.put(nome, getOpcoesProduto(nome));
        }
      }
    } catch (SQLException e) {
      throw new Exception("Erro ao carregar acompanhamento: " + e.getMessage());
    }
    return acompanhamento;
  }

  private Map<String, OpcoesProduto> carregarBebida(String menuNome) throws Exception {
    Map<String, OpcoesProduto> bebida = new HashMap<>();
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT opcoes_produto_nome FROM opcoes_menu_bebida WHERE opcoes_menu_nome = ?")) {
      stm.setString(1, menuNome);
      ResultSet rs = stm.executeQuery();
      while (rs.next()) {
        String nome = rs.getString("opcoes_produto_nome");
        if (existeOpcoesProduto(nome)) {
          bebida.put(nome, getOpcoesProduto(nome));
        }
      }
    } catch (SQLException e) {
      throw new Exception("Erro ao carregar bebida: " + e.getMessage());
    }
    return bebida;
  }

  private OpcoesProduto getOpcoesProduto(String nome) throws Exception {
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

  private boolean existeOpcoesProduto(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM opcoes_produto WHERE nome = ?")) {
      stm.setString(1, nome);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar opção de produto: " + e.getMessage());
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
        Ingrediente ing = new Ingrediente(nomeIngrediente, "Padrão");
        List<String> opcoesConfecao = carregarOpcoesConfecao(nomeIngrediente);
        ingredientes.add(new OpcoesIngrediente(ing, opcoesConfecao));
      }
    }
    return ingredientes;
  }

  private List<String> carregarOpcoesConfecao(String nomeIngrediente) throws SQLException {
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
}
