package dss.business.SubTarefa;

import dss.business.SubPedido.Ingrediente;
import dss.business.SubPedido.Pedido;
import dss.data.OpcoesTarefaDAO;
import dss.data.PostoDAO;
import dss.data.TarefaDAO;

import java.util.List;

public class GesTarefaFacade implements IGesTarefa {

    /* =======================
      DAOs
      ======================= */
    private final OpcoesTarefaDAO opcoesTarefaDAO;
    private final TarefaDAO tarefaDAO;
    private final PostoDAO postoDAO;

    public GesTarefaFacade() {
        this.opcoesTarefaDAO = new OpcoesTarefaDAO();
        this.tarefaDAO = new TarefaDAO();
        this.postoDAO = new PostoDAO();
    }

    @Override
    public List<Integer> listaTarefasAFazerPorPosto(int idPosto) {
        try {
            return postoDAO.getTarefasAFazer(idPosto);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter tarefas a fazer por Posto", e);
        }
    }

    @Override
    public List<Integer> listaTarefasEmEsperaPorPosto(int idPosto) {
        try {
            return postoDAO.getTarefasEmEspera(idPosto);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter tarefas a fazer por Posto", e);
        }
    }
    
    @Override
    public String getTarefaDescricao(int tarefaId){
        try{
            Tarefa t = tarefaDAO.get(tarefaId);
            return t.getDescricao();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter decricao tarefa", e);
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
            throw new RuntimeException("Erro ao concluir Tarefa", e);
        }
    }

    public boolean adiarTarefa(int idTarefa) {
        try {
            tarefaDAO.adiarTarefa(idTarefa);
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adiar Tarefa", e);
        }
    }

    public boolean resumirTarefa(int idTarefa) {
        try {
            tarefaDAO.resumirTarefa(idTarefa);
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adiar Tarefa", e);
        }
    }
    public boolean pedirIngrediente(int idTarefa) {
        try {
            adiarTarefa(idTarefa);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao pedir ingrediente", e);
        }
    }

    public boolean existePosto(int id){
        try {
            return this.postoDAO.existe(id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao verificar Posto", e);
        }
    }

    @Override
    public boolean comecarTarefa(int idTarefa, int idPosto){
        try{
            postoDAO.realizarTarefa(idTarefa, idPosto);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao começar tarefa", e);
        }
    }

    @Override
    public void submeteTarefas(Pedido pedido) {

        try {
            List<Ingrediente> ingredientes = pedido.getIngredientes();

            if (ingredientes == null || ingredientes.isEmpty()) {
                return;
            }

            for (Ingrediente ingrediente : ingredientes) {

                OpcoesTarefa opcao =
                        opcoesTarefaDAO.get(ingrediente.getNomeIngrediente());

                if (opcao == null) {
                    throw new Exception(
                            "Não existe opção de tarefa para ingrediente: "
                                    + ingrediente.getNomeIngrediente()
                    );
                }

                Tarefa tarefa = new Tarefa(
                        opcao.getDuracao(),
                        opcao.getDescricao(),
                        opcao.getTipoPosto(),
                        ingrediente,
                        pedido,
                        EstadoTarefa.A_FAZER,
                        false
                );

                int postoId =
                        postoDAO.getPostoPorTipo(opcao.getTipoPosto());

                postoDAO.addTarefa(postoId, tarefa);
            }

            OpcoesTarefa entrega =
                    opcoesTarefaDAO.getDescricao("Entrega");

            if (entrega == null) {
                throw new Exception("Opção de tarefa 'Entrega' não definida");
            }

            Tarefa tarefaEntrega = new Tarefa(
                    entrega.getDuracao(),
                    entrega.getDescricao(),
                    entrega.getTipoPosto(),
                    null,
                    pedido,
                    EstadoTarefa.A_FAZER,
                    true
            );

            int postoEntrega =
                    postoDAO.getPostoPorTipo(entrega.getTipoPosto());

            postoDAO.addTarefa(postoEntrega, tarefaEntrega);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erro ao distribuir tarefas pelos postos", e
            );
        }
    }

    @Override
    public void terminarTarefa(int idPosto, int idTarefa) {
        try{
            postoDAO.terminarTarefa(idPosto, idTarefa);

        }catch(Exception e){
            throw new RuntimeException("Erro terminar tarefa", e);
        }
    }

    @Override
    public String getNotaPedido(int idTarefa){
        try{
            return tarefaDAO.get(idTarefa).getPedido().getNota();
        }catch(Exception e){
            throw new RuntimeException("Erro terminar tarefa", e);
        }
    }
}