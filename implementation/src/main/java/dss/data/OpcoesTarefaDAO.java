package dss.data;

import dss.business.SubTarefa.OpcoesTarefa;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OpcoesTarefaDAO {

    public OpcoesTarefa get(String ingredienteNome) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                """
                SELECT ingrediente_nome, descricao, duracao, tipo_posto
                FROM opcoes_tarefa
                WHERE ingrediente_nome = ?
                """
        )) {

            stm.setString(1, ingredienteNome);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                return null;
            }

            return new OpcoesTarefa(
                    rs.getString("ingrediente_nome"),
                    rs.getString("descricao"),
                    rs.getInt("duracao"),        // segundos
                    rs.getString("tipo_posto")
            );

        } catch (SQLException e) {
            throw new Exception(
                    "Erro ao obter opção de tarefa para ingrediente: " + ingredienteNome,
                    e
            );
        }
    }

    public OpcoesTarefa getDescricao(String descricao) throws Exception {
        String sql = """
        SELECT ingrediente_nome, descricao, duracao, tipo_posto
        FROM opcoes_tarefa
        WHERE descricao = ?
    """;

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setString(1, descricao);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                return null;
            }

            return new OpcoesTarefa(
                    rs.getString("ingrediente_nome"),
                    rs.getString("descricao"),
                    rs.getInt("duracao"),
                    rs.getString("tipo_posto")
            );

        } catch (SQLException e) {
            throw new Exception("Erro ao obter opção de tarefa para descrição: " + descricao, e);
        }
    }



}
