package dss.buisness.SubTarefa;

import dss.data.OpcoesMenuDAO;
import dss.data.PedidoDAO;
import dss.data.PostoDAO;
import dss.data.TarefaDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GesTarefaFacade implements IGesTarefa {

    /* =======================
      DAOs
      ======================= */
    private final TarefaDAO tarefaDAO;
    private final PostoDAO postoDAO;

    public GesTarefaFacade() {
        this.tarefaDAO = new TarefaDAO();
        this.postoDAO = new PostoDAO();
    }

    public List<String> listaTarefasPorPostos(int idPosto) {
        try {
            Object tarefa = tarefaDAO.get(idPosto);

            List<String> descricoes = new ArrayList<>();
            if (tarefa != null) {
                descricoes.add((String) tarefa.getClass().getMethod("getDescricao").invoke(tarefa));
                return descricoes;
            } else {
                throw new IllegalArgumentException("Posto inexistente: " + idPosto);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter tarefas por posto", e);
        }
    }

    public boolean concluirTarefa(int idPosto, int idTarefa) {
        try {
            Object tarefa = tarefaDAO.get(idTarefa);

            if (tarefa != null) {
                tarefa.getClass().getMethod("tarefaRealizada").invoke(tarefa);
                return true;
            }
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao concluir tarefa", e);
        }
    }

    public boolean adiarTarefa(int idPosto, int idTarefa) {
        try {
            Object posto = postoDAO.get(idPosto);
            if (posto != null) {
                posto.getClass().getMethod("adiarTarefa", int.class).invoke(posto, idTarefa);
                return true;
            }
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adiar tarefa", e);
        }
    }

    public boolean pedirIngrediente(int idPostos, int idTarefa) {
        try {
            adiarTarefa(idPostos, idTarefa);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao pedir ingrediente", e);
        }
    }
}