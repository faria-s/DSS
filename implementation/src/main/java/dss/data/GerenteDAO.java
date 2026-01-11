package dss.data;

import dss.business.SubAdministracao.Restaurante;
import dss.business.subUtilizadores.Gerente;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GerenteDAO {

    public Gerente get(String nrUtilizador) throws Exception {
        String sql = "SELECT * FROM gerentes WHERE nrUtilizador = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setString(1, nrUtilizador);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                throw new Exception("Gerente não encontrado.");
            }

            int idRestaurante = rs.getInt("idRestaurante");

            Restaurante restaurante = getRestauranteBasico(idRestaurante);

            Gerente g = new Gerente(
                    rs.getString("nrUtilizador"),
                    rs.getString("password"),
                    rs.getString("nome"));

            g.setRestaurante(restaurante);
            return g;
        }
    }

    public boolean containsKey(String nrUtilizador, String pass) throws Exception {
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

    private Restaurante getRestauranteBasico(int id) throws Exception {
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(
                "SELECT id, nome FROM restaurante WHERE id = ?")) {

            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            if (!rs.next()) {
                throw new Exception("Restaurante não encontrado.");
            }

            return new Restaurante(
                    rs.getString("nome"),
                    rs.getInt("id"));
        } catch (SQLException e) {
            throw new Exception("Erro ao obter restaurante: " + e.getMessage(), e);
        }
    }
}
