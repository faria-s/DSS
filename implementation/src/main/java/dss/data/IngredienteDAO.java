package dss.data;

import dss.business.SubPedido.Ingrediente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IngredienteDAO {

  public Ingrediente get(String nome) throws Exception {
    try (PreparedStatement stm = Conexao.conexao.prepareStatement(
        "SELECT nome FROM ingrediente WHERE nome = ?")) {
      stm.setString(1, nome);
      ResultSet rs = stm.executeQuery();
      if (!rs.next()) {
        return null;
      }
      return new Ingrediente(nome);
    } catch (SQLException e) {
      throw new Exception("Erro ao obter ingrediente: " + e.getMessage());
    }
  }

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
