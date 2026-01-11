package dss.data;

import dss.business.SubPedido.Ingrediente;
import dss.business.SubPedido.Pedido;
import dss.business.SubTarefa.EstadoTarefa;
import dss.business.SubTarefa.Posto;
import dss.business.SubTarefa.Tarefa;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class PostoDAO {

    public Posto get(int id) throws Exception {
        Posto posto = getPostoBase(id);
        if (posto == null)
            return null;

        carregarTarefas(posto);
        carregarStock(posto);

        return posto;
    }

    public void put(Integer id, Posto posto) throws Exception {
        if (posto == null) {
            throw new IllegalArgumentException("Posto não pode ser null");
        }
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        guardarPostoBase(id, posto);
        guardarTarefas(id, posto);
        guardarStock(id, posto);
    }

    public void remove(int id) throws Exception {
        String sql = "DELETE FROM posto WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao remover posto: " + e.getMessage(), e);
        }
    }

    public boolean containsKey(int id) throws Exception {
        String sql = "SELECT id FROM posto WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new Exception("Erro ao verificar posto: " + e.getMessage(), e);
        }
    }

    public List<Integer> keySet() throws Exception {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id FROM posto";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("id"));
            }
            return ids;
        } catch (SQLException e) {
            throw new Exception("Erro ao obter IDs de postos: " + e.getMessage(), e);
        }
    }

    private Posto getPostoBase(int id) throws Exception {
        String sql = "SELECT id, descricao FROM posto WHERE id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (!rs.next()) {
                return null;
            }
            return new Posto(rs.getString("descricao"), rs.getInt("id"));
        } catch (SQLException e) {
            throw new Exception("Erro ao obter posto: " + e.getMessage(), e);
        }
    }

    private void guardarPostoBase(int id, Posto posto) throws Exception {
        String sql = "INSERT INTO posto (id, descricao) VALUES (?, ?) " +
                "ON DUPLICATE KEY UPDATE descricao = VALUES(descricao)";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            stm.setString(2, posto.getDescricao());
            stm.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Erro ao guardar posto: " + e.getMessage(), e);
        }
    }

    private void carregarTarefas(Posto posto) throws Exception {
        Queue<Tarefa> aFazer = new LinkedList<>();
        Queue<Tarefa> emEspera = new LinkedList<>();
        Tarefa aRealizar = null;

        String sql = "SELECT t.id, t.duracao, t.descricao, t.tipo_posto, t.estado, t.is_ultima, " +
                "t.pedido_id, t.ingrediente_nome, pt.estado as pt_estado " +
                "FROM tarefa t " +
                "JOIN posto_tarefa pt ON t.id = pt.tarefa_id " +
                "WHERE pt.posto_id = ? ORDER BY t.id";

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, posto.getId());
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Tarefa tarefa = buildTarefa(rs);
                String estadoPT = rs.getString("pt_estado");

                if ("A_FAZER".equals(estadoPT)) {
                    aFazer.add(tarefa);
                } else if ("EM_ESPERA".equals(estadoPT)) {
                    emEspera.add(tarefa);
                } else if ("EM_PROCESSAMENTO".equals(estadoPT)) {
                    aRealizar = tarefa;
                }
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao carregar tarefas: " + e.getMessage(), e);
        }

        posto.setAFazer(aFazer);
        posto.setEmEspera(emEspera);
        posto.setARealizar(aRealizar);
    }

    private void guardarTarefas(int postoId, Posto posto) throws Exception {
        // Delete existing links for this posto
        String sqlDelete = "DELETE FROM posto_tarefa WHERE posto_id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sqlDelete)) {
            stm.setInt(1, postoId);
            stm.executeUpdate();
        }

        // Re-insert links (tarefas already exist in DB with their IDs)
        guardarTarefasLinks(postoId, posto.getAFazer(), "A_FAZER");
        guardarTarefasLinks(postoId, posto.getEmEspera(), "EM_ESPERA");

        if (posto.getARealizar() != null) {
            guardarTarefaLink(postoId, posto.getARealizar().getId(), "EM_PROCESSAMENTO");
        }
    }

    private void guardarTarefasLinks(int postoId, Queue<Tarefa> tarefas, String estado) throws Exception {
        for (Tarefa t : tarefas) {
            if (t.getId() > 0) {
                guardarTarefaLink(postoId, t.getId(), estado);
            } else {
                int tarefaId = inserirNovaTarefa(t);
                guardarTarefaLink(postoId, tarefaId, estado);
            }
        }
    }

    private void guardarTarefaLink(int postoId, int tarefaId, String estado) throws Exception {
        String sql = "INSERT INTO posto_tarefa (posto_id, tarefa_id, estado) VALUES (?, ?, ?)";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, postoId);
            stm.setInt(2, tarefaId);
            stm.setString(3, estado);
            stm.executeUpdate();
        }
    }

    private int inserirNovaTarefa(Tarefa tarefa) throws Exception {
        String sql = "INSERT INTO tarefa (duracao, descricao, tipo_posto, estado, is_ultima, pedido_id, ingrediente_nome) "
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stm.setInt(1, tarefa.getDuracao());
            stm.setString(2, tarefa.getDescricao());
            stm.setString(3, tarefa.getTipoPosto());
            stm.setString(4, tarefa.getEstado().name());
            stm.setBoolean(5, tarefa.isUltima());
            stm.setInt(6, tarefa.getPedido().getId());
            stm.setString(7, tarefa.getIngrediente() != null ? tarefa.getIngrediente().getNomeIngrediente() : null);
            stm.executeUpdate();

            try (ResultSet keys = stm.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
            throw new Exception("Não foi possível obter ID da tarefa");
        }
    }

    private void carregarStock(Posto posto) throws Exception {
        Map<String, Integer> stock = new HashMap<>();
        String sql = "SELECT ingrediente_nome, quantidade FROM posto_stock WHERE posto_id = ?";

        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sql)) {
            stm.setInt(1, posto.getId());
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                stock.put(rs.getString("ingrediente_nome"), rs.getInt("quantidade"));
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao carregar stock: " + e.getMessage(), e);
        }

        posto.setStock(stock);
    }

    private void guardarStock(int postoId, Posto posto) throws Exception {
        // Delete existing stock
        String sqlDelete = "DELETE FROM posto_stock WHERE posto_id = ?";
        try (PreparedStatement stm = Conexao.conexao.prepareStatement(sqlDelete)) {
            stm.setInt(1, postoId);
            stm.executeUpdate();
        }

        // Insert new stock
        String sqlInsert = "INSERT INTO posto_stock (posto_id, ingrediente_nome, quantidade) VALUES (?, ?, ?)";
        for (Map.Entry<String, Integer> entry : posto.getStock().entrySet()) {
            try (PreparedStatement stm = Conexao.conexao.prepareStatement(sqlInsert)) {
                stm.setInt(1, postoId);
                stm.setString(2, entry.getKey());
                stm.setInt(3, entry.getValue());
                stm.executeUpdate();
            }
        }
    }

    private Tarefa buildTarefa(ResultSet rs) throws Exception {
        EstadoTarefa estado = EstadoTarefa.valueOf(rs.getString("estado"));

        String ingredienteNome = rs.getString("ingrediente_nome");
        Ingrediente ingrediente = ingredienteNome != null ? new Ingrediente(ingredienteNome) : null;

        int pedidoId = rs.getInt("pedido_id");
        Pedido pedido = new Pedido(pedidoId);

        Tarefa tarefa = new Tarefa(
                rs.getInt("duracao"),
                rs.getString("descricao"),
                rs.getString("tipo_posto"),
                ingrediente,
                pedido,
                estado,
                rs.getBoolean("is_ultima"));

        tarefa.setId(rs.getInt("id"));
        return tarefa;
    }
}
