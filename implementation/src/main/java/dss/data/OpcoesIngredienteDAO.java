package dss.data;

import dss.buisness.SubPedido.Ingrediente;
import dss.buisness.SubPedido.OpcoesIngrediente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para OpcoesIngrediente.
 */
public class OpcoesIngredienteDAO {

    /* =========================
       GET (key-based access)
       ========================= */
    public OpcoesIngrediente get(String nomeIngrediente) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT nome FROM ingrediente WHERE nome = ?")) {

            stm.setString(1, nomeIngrediente);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                throw new Exception("Ingrediente não encontrado.");
            }

            // Use nomeIngrediente as identifier
            List<String> alergenicos = carregarAlergenicos(nomeIngrediente);
            Ingrediente ingrediente = new Ingrediente(
                    nomeIngrediente,
                    "Padrão", // default confeção; adjust if needed
                    alergenicos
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
    /* =========================
       EXISTS
       ========================= */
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

    /* =========================
       KEYS
       ========================= */
    public List<String> getAllKeys() throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT nome FROM ingrediente")) {

            ResultSet rs = stm.executeQuery();
            List<String> keys = new ArrayList<>();

            while (rs.next()) {
                keys.add(rs.getString("nome"));
            }
            return keys;

        } catch (SQLException e) {
            throw new Exception("Erro ao obter ingredientes: " + e.getMessage());
        }
    }

    /* =========================
       VALUES
       ========================= */
    public List<OpcoesIngrediente> getAll() throws Exception {
        List<OpcoesIngrediente> result = new ArrayList<>();

        for (String nome : getAllKeys()) {
            result.add(get(nome));
        }
        return result;
    }

    /* =========================
       HELPERS (private)
       ========================= */
    private List<String> carregarOpcoesConfecao(int ingredienteId) throws SQLException {
        List<String> opcoes = new ArrayList<>();

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT opcao FROM opcoes_confecao WHERE ingrediente_id = ?")) {

            stm.setInt(1, ingredienteId);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                opcoes.add(rs.getString("opcao"));
            }
        }
        return opcoes;
    }

    private List<String> carregarAlergenicos(int ingredienteId) throws SQLException {
        List<String> alergenicos = new ArrayList<>();

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT nome FROM alergenico WHERE ingrediente_id = ?")) {

            stm.setInt(1, ingredienteId);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                alergenicos.add(rs.getString("nome"));
            }
        }
        return alergenicos;
    }
}
