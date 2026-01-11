package dss.data;

import dss.business.SubPedido.Pedido;
import dss.business.SubPedido.Produto;

import java.sql.*;

/**
 * DAO para a entidade Pedido.
 */
public class PedidoDAO {

  public java.util.List<Integer> keySet() throws Exception {
    java.util.List<Integer> ids = new java.util.ArrayList<>();
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id FROM pedido")) {
      ResultSet rs = stm.executeQuery();
      while (rs.next()) {
        ids.add(rs.getInt("id"));
      }
      return ids;
    } catch (SQLException e) {
      throw new Exception("Erro ao obter IDs de pedidos: " + e.getMessage(), e);
    }
  }

  public void put(Integer id, Pedido pedido) throws Exception {
    if (pedido == null) {
      throw new IllegalArgumentException("Pedido não pode ser null");
    }
    if (id == null || id <= 0) {
      throw new IllegalArgumentException("ID inválido");
    }

    String sql = """
        INSERT INTO pedido (id, nota, entrega, hora_inicio, hora_fim)
        VALUES (?, ?, ?, ?, ?)
        ON DUPLICATE KEY UPDATE
          nota = VALUES(nota),
          entrega = VALUES(entrega),
          hora_fim = VALUES(hora_fim)
        """;

    try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
      stm.setInt(1, id);
      stm.setString(2, pedido.getNota());
      stm.setString(3, pedido.getEntrega());

      if (pedido.getHoraInicio() != null) {
        stm.setTimestamp(4, Timestamp.valueOf(pedido.getHoraInicio()));
      } else {
        stm.setNull(4, Types.TIMESTAMP);
      }

      if (pedido.getHoraFim() != null) {
        stm.setTimestamp(5, Timestamp.valueOf(pedido.getHoraFim()));
      } else {
        stm.setNull(5, Types.TIMESTAMP);
      }
      stm.executeUpdate();

      guardarProdutos(id, pedido);
    } catch (SQLException e) {
      throw new Exception("Erro ao guardar pedido: " + e.getMessage(), e);
    }
  }

  /**
   * Remove um pedido.
   */
  public void remove(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM pedido WHERE id = ?")) {
      stm.setInt(1, id);
      stm.executeUpdate();
    } catch (SQLException e) {
      throw new Exception("Erro ao remover pedido: " + e.getMessage());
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
      Pedido pedido = new Pedido(id);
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

  /**
   * Verifica se um pedido existe.
   */
  public boolean containsKey(int id) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT id FROM pedido WHERE id = ?")) {
      stm.setInt(1, id);
      ResultSet rs = stm.executeQuery();
      return rs.next();
    } catch (SQLException e) {
      throw new Exception("Erro ao verificar pedido: " + e.getMessage());
    }
  }

  private void guardarProdutos(int id, Pedido pedido) throws SQLException {
    // Delete existing products for this pedido
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "DELETE FROM pedido_produto WHERE pedido_id = ?")) {
      stm.setInt(1, id);
      stm.executeUpdate();
    }

    // Insert all products from the pedido
    String insertSql = "INSERT INTO pedido_produto (pedido_id, produto_nome, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(insertSql)) {
      // Group products by name and count quantities
      java.util.Map<String, Object[]> produtosAgrupados = new java.util.HashMap<>();
      for (Produto p : pedido.getProdutos()) {
        String nome = p.getNome();
        float preco = p.getPreco();
        produtosAgrupados.computeIfAbsent(nome, k -> new Object[] { 0, preco });
        produtosAgrupados.get(nome)[0] = (int) produtosAgrupados.get(nome)[0] + 1;
      }

      for (java.util.Map.Entry<String, Object[]> entry : produtosAgrupados.entrySet()) {
        stm.setInt(1, id);
        stm.setString(2, entry.getKey());
        stm.setInt(3, (int) entry.getValue()[0]); // quantidade
        stm.setInt(4, ((Float) entry.getValue()[1]).intValue()); // preco
        stm.addBatch();
      }
      stm.executeBatch();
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
}
