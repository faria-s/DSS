package dss.data;

import dss.business.subUtilizadores.Administrador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdministradorDAO {

    public Administrador get(String nrUtilizador) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT * FROM admin WHERE nrUtilizador = ?")) {
            stm.setString(1, nrUtilizador);
            ResultSet rs = stm.executeQuery();
            if (!rs.next()) {
                throw new Exception("Funcionário não encontrado.");
            }
            return new Administrador(
                    rs.getString("nrUtilizador"),
                    rs.getString("password"),
                    rs.getString("nome")
            );
        }
    }

    public boolean existe(String nrUtilizador, String pass) throws Exception {
        String sql = "SELECT 1 FROM gerentes WHERE nrUtilizador = ? AND password = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setString(1, nrUtilizador);
            stm.setString(2, pass);
            ResultSet rs = stm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new Exception("Erro ao verificar existência do Gerentes: " + e.getMessage(), e);
        }
    }
}
