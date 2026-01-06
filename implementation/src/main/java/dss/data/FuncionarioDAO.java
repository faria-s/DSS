package dss.data;

import dss.business.subUtilizadores.Funcionario;

import java.sql.*;

public class FuncionarioDAO {

    public Funcionario get(String nrUtilizador) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT * FROM funcionario WHERE nrUtilizador = ?")) {
            stm.setString(1, nrUtilizador);
            ResultSet rs = stm.executeQuery();
            if (!rs.next()) {
                throw new Exception("Funcionário não encontrado.");
            }
            return new Funcionario(
                    rs.getString("nrUtilizador"),
                    rs.getString("password"),
                    rs.getString("nome"),
                    rs.getInt("idPosto")
            );
        }
    }

    public boolean existe(String nrUtilizador, String pass) throws Exception {
        String sql = "SELECT 1 FROM funcionario WHERE nrUtilizador = ? AND password = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setString(1, nrUtilizador);
            stm.setString(2, pass);
            ResultSet rs = stm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new Exception("Erro ao verificar existência do funcionário: " + e.getMessage(), e);
        }
    }

}
