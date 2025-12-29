package dss.data;

import dss.buisness.SubPedido.Pedido;
import dss.buisness.SubPedido.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade Pedido.
 */
public class PedidoDAO {

  /**
   * Cria um pedido vazio e retorna o ID.
   */
  public int criar() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO pedido (nota) VALUES (NULL)",
        Statement.RETURN_GENERATED_KEYS)) {
      stm.executeUpdate();
      ResultSet keys = stm.getGeneratedKeys();
      if (keys.next()) {
        return keys.getInt(1);
      }
      return -1;
    } catch (SQLException e) {
      throw new Exception("Erro ao criar pedido: " + e.getMessage());
    }
  }

  /**
   * Remove um pedido.
   */
  public void remover(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM pedido WHERE id = ?")) {
      stm.setInt(1, id);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover pedido: " + e.getMessage());
    }
  }

  /**
   * Adiciona/atualiza a nota de um pedido.
   */
  public void adicionarNota(int id, String nota) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "UPDATE pedido SET nota = ? WHERE id = ?")) {
      stm.setString(1, nota);
      stm.setInt(2, id);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar nota: " + e.getMessage());
    }
  }

  /**
   * Adiciona um produto ao pedido com quantidade e preço.
   * 
   * @return ID do item adicionado
   */
  public int adicionarProduto(int pedidoId, String produtoNome, int quantidade, int precoUnitario) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "INSERT INTO pedido_produto (pedido_id, produto_nome, quantidade, preco_unitario) VALUES (?, ?, ?, ?)",
        Statement.RETURN_GENERATED_KEYS)) {
      stm.setInt(1, pedidoId);
      stm.setString(2, produtoNome);
      stm.setInt(3, quantidade);
      stm.setInt(4, precoUnitario);
      stm.executeUpdate();
      ResultSet keys = stm.getGeneratedKeys();
      if (keys.next()) {
        return keys.getInt(1);
      }
      return -1;
    } catch (SQLException e) {
      throw new Exception("Erro ao adicionar produto: " + e.getMessage());
    }
  }

  /**
   * Remove um item do pedido pelo ID do item.
   */
  public void removerItem(int itemId) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM pedido_produto WHERE id = ?")) {
      stm.setInt(1, itemId);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover item: " + e.getMessage());
    }
  }

  /**
   * Atualiza a quantidade de um item.
   */
  public void atualizarQuantidade(int itemId, int quantidade) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "UPDATE pedido_produto SET quantidade = ? WHERE id = ?")) {
      stm.setInt(1, quantidade);
      stm.setInt(2, itemId);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao atualizar quantidade: " + e.getMessage());
    }
  }

  /**
   * Obtém um pedido com todos os produtos.
   */
  public Pedido get(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT * FROM pedido WHERE id = ?")) {
      stm.setInt(1, id);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        throw new Exception("Pedido não encontrado.");
      }
      Pedido pedido = new Pedido(rs.getInt("id"));
      String nota = rs.getString("nota");
      if (nota != null) {
        pedido.setNota(nota);
      }
      carregarProdutos(pedido, id);
      return pedido;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter pedido: " + e.getMessage());
    }
  }

  private void carregarProdutos(Pedido pedido, int pedidoId) throws SQLException {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id, produto_nome, quantidade, preco_unitario FROM pedido_produto WHERE pedido_id = ?")) {
      stm.setInt(1, pedidoId);
      ResultSet rs = stm.executeQuery();
      while (rs.next()) {
        String nome = rs.getString("produto_nome");
        int quantidade = rs.getInt("quantidade");
        int preco = rs.getInt("preco_unitario");
        // Adiciona o produto com a quantidade
        for (int i = 0; i < quantidade; i++) {
          Produto p = new Produto(nome);
          p.setPreco(preco);
          pedido.addProduto(p);
        }
      }
    }
  }

  /**
   * Calcula o total de um pedido.
   */
  public int calcularTotal(int pedidoId) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT SUM(quantidade * preco_unitario) as total FROM pedido_produto WHERE pedido_id = ?")) {
      stm.setInt(1, pedidoId);
      ResultSet rs = stm.executeQuery();
      if (rs.next()) {
        return rs.getInt("total");
      }
      return 0;
    } catch (SQLException e) {
      throw new Exception("Erro ao calcular total: " + e.getMessage());
    }
  }

  /**
   * Verifica se um pedido existe.
   */
  public boolean existe(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id FROM pedido WHERE id = ?")) {
      stm.setInt(1, id);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar pedido: " + e.getMessage());
    }
  }

  /**
   * Obtém todos os IDs de pedidos.
   */
  public List<Integer> getAllKeys() throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id FROM pedido")) {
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
}
