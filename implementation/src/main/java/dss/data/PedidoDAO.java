package dss.data;

import dss.business.SubPedido.Pedido;
import dss.business.SubPedido.Produto;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para a entidade Pedido.
 */
public class PedidoDAO {

    public int getNextId() throws Exception {
        String sql = "SELECT AUTO_INCREMENT FROM INFORMATION_SCHEMA.TABLES " +
                "WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'pedido'";
        try (PreparedStatement stmt = Conexao.conexao.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("AUTO_INCREMENT");
            } else {
                throw new Exception("Não foi possível obter o próximo ID para pedidos.");
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao calcular próximo ID de pedido: " + e.getMessage(), e);
        }
    }


    public void inserir(Pedido pedido) throws Exception {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido não pode ser null");
        }

        if (pedido.getId() <= 0) {
            throw new IllegalArgumentException("Pedido deve ter um ID válido para inserir manualmente.");
        }

        LocalDateTime agora = LocalDateTime.now();
        pedido.setHoraInicio(agora);

        String sql = """
        INSERT INTO pedido (id, nota, entrega, hora_inicio, hora_fim)
        VALUES (?, ?, ?, ?, ?)
    """;

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, pedido.getId());
            stm.setString(2, pedido.getNota());
            stm.setString(3, pedido.getEntrega());
            stm.setTimestamp(4, Timestamp.valueOf(agora));

            if (pedido.getHoraFim() != null) {
                stm.setTimestamp(5, Timestamp.valueOf(pedido.getHoraFim()));
            } else {
                stm.setNull(5, Types.TIMESTAMP);
            }

            stm.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Erro ao inserir pedido com ID definido: " + e.getMessage(), e);
        }
    }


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

}
