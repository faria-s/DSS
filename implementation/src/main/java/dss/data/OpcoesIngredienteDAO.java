package dss.data;

import dss.business.SubPedido.Ingrediente;
import dss.business.SubPedido.OpcoesIngrediente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para OpcoesIngrediente.
 */
public class OpcoesIngredienteDAO {

    public OpcoesIngrediente get(String nomeIngrediente) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT nome FROM ingrediente WHERE nome = ?")) {

            stm.setString(1, nomeIngrediente);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                throw new Exception("Ingrediente não encontrado.");
            }

            List<String> alergenicos = carregarAlergenicos(nomeIngrediente);
            Ingrediente ingrediente = new Ingrediente(
                    nomeIngrediente,
                    "Padrão"
            );

            List<String> opcoesConfecao = carregarOpcoesConfecao(nomeIngrediente);

            return new OpcoesIngrediente(ingrediente, opcoesConfecao);

        } catch (SQLException e) {
            throw new Exception("Erro ao obter opções do ingrediente: " + e.getMessage());
        }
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

    public boolean existe(String nomeIngrediente) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT nome FROM ingrediente WHERE nome = ?")) {

            stm.setString(1, nomeIngrediente);
            ResultSet rs = stm.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            throw new Exception("Erro ao verificar ingrediente: " + e.getMessage());
        }
    }

}
