package dss.data;

import dss.buisness.SubPedido.OpcoesProduto;
import dss.buisness.SubPedido.OpcoesMenu;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OpcoesMenuDAO {
  private OpcoesProdutoDAO opcoesProdutoDAO = new OpcoesProdutoDAO();

  public void adicionar(String pratoPrincipalNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO opcoes_menu (prato_principal_nome) VALUES (?)")) {
      stm.setString(1, pratoPrincipalNome);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar opção de menu: " + e.getMessage());
    }
  }

  public void remover(String pratoPrincipalNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM opcoes_menu WHERE prato_principal_nome = ?")) {
      stm.setString(1, pratoPrincipalNome);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover opção de menu: " + e.getMessage());
    }
  }

  public void adicionarAcompanhamento(String menuNome, String acompanhamentoNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO opcoes_menu_acompanhamento (opcoes_menu_nome, opcoes_produto_nome) VALUES (?, ?)")) {
      stm.setString(1, menuNome);
      stm.setString(2, acompanhamentoNome);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar acompanhamento: " + e.getMessage());
    }
  }

  public void adicionarBebida(String menuNome, String bebidaNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO opcoes_menu_bebida (opcoes_menu_nome, opcoes_produto_nome) VALUES (?, ?)")) {
      stm.setString(1, menuNome);
      stm.setString(2, bebidaNome);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar bebida: " + e.getMessage());
    }
  }

  public OpcoesMenu get(String pratoPrincipalNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM opcoes_menu WHERE prato_principal_nome = ?")) {
      stm.setString(1, pratoPrincipalNome);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        throw new Exception("Opção de menu não encontrada.");
      }
      OpcoesProduto pratoPrincipal = opcoesProdutoDAO.get(pratoPrincipalNome);
      Map<String, OpcoesProduto> acompanhamento = carregarAcompanhamento(pratoPrincipalNome);
      Map<String, OpcoesProduto> bebida = carregarBebida(pratoPrincipalNome);
      return new OpcoesMenu(pratoPrincipal, acompanhamento, bebida);
    } catch (SQLException e) {
      throw new Exception("Erro ao obter opção de menu: " + e.getMessage());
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
        if (opcoesProdutoDAO.existe(nome)) {
          acompanhamento.put(nome, opcoesProdutoDAO.get(nome));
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
        if (opcoesProdutoDAO.existe(nome)) {
          bebida.put(nome, opcoesProdutoDAO.get(nome));
        }
      }
    } catch (SQLException e) {
      throw new Exception("Erro ao carregar bebida: " + e.getMessage());
    }
    return bebida;
  }

  public boolean existe(String pratoPrincipalNome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT prato_principal_nome FROM opcoes_menu WHERE prato_principal_nome = ?")) {
      stm.setString(1, pratoPrincipalNome);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar opção de menu: " + e.getMessage());
    }
  }

  public List<String> getAllKeys() throws Exception {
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
}
