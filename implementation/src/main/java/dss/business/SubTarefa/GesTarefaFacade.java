package dss.business.SubTarefa;

import dss.business.SubPedido.Ingrediente;
import dss.business.SubPedido.Pedido;
import dss.data.OpcoesTarefaDAO;
import dss.data.PedidoDAO;
import dss.data.PostoDAO;
import dss.data.TarefaDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Random;

public class GesTarefaFacade implements IGesTarefa {

    private final OpcoesTarefaDAO opcoesTarefaDAO;
    private final TarefaDAO tarefaDAO;
    private final PostoDAO postoDAO;
    private final PedidoDAO pedidoDAO;

    public GesTarefaFacade() {
        this.opcoesTarefaDAO = new OpcoesTarefaDAO();
        this.tarefaDAO = new TarefaDAO();
        this.postoDAO = new PostoDAO();
        this.pedidoDAO = new PedidoDAO();
    }

    @Override
    public List<Integer> listaTarefasAFazerPorPosto(int idPosto) {
        try {
            Posto posto = postoDAO.get(idPosto);
            List<Integer> ids = new ArrayList<>();
            for (Tarefa t : posto.getAFazer()) {
                ids.add(t.getId());
            }
            return ids;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter tarefas a fazer por Posto", e);
        }
    }

    @Override
    public List<Integer> listaTarefasEmEsperaPorPosto(int idPosto) {
        try {
            Posto posto = postoDAO.get(idPosto);
            List<Integer> ids = new ArrayList<>();
            for (Tarefa t : posto.getEmEspera()) {
                ids.add(t.getId());
            }
            return ids;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter tarefas em espera por Posto", e);
        }
    }

    @Override
    public String getTarefaDescricao(int tarefaId) {
        try {
            Tarefa t = tarefaDAO.get(tarefaId);
            return t.getDescricao();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter descrição tarefa", e);
        }
    }

    public boolean concluirTarefa(int idPosto, int idTarefa) {
        try {
            Tarefa tarefa = tarefaDAO.get(idTarefa);
            if (tarefa != null) {
                tarefa.setEstado(EstadoTarefa.CONCLUIDA);
                tarefaDAO.put(idTarefa, tarefa);
                return true;
            }
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao concluir Tarefa", e);
        }
    }

    public boolean adiarTarefa(int idTarefa) {
        try {
            Tarefa tarefa = tarefaDAO.get(idTarefa);
            tarefa.setEstado(EstadoTarefa.EM_ESPERA);
            tarefaDAO.put(idTarefa, tarefa);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adiar Tarefa", e);
        }
    }

    public boolean resumirTarefa(int idTarefa) {
        try {
            Tarefa tarefa = tarefaDAO.get(idTarefa);
            tarefa.setEstado(EstadoTarefa.A_FAZER);
            tarefaDAO.put(idTarefa, tarefa);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao resumir Tarefa", e);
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

    public boolean existePosto(int id) {
        try {
            return this.postoDAO.containsKey(id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao verificar Posto", e);
        }
    }

    @Override
    public boolean comecarTarefa(int tarefaId, int postoId) {
        try {
            Tarefa tarefa = tarefaDAO.get(tarefaId);
            Ingrediente ingrediente = tarefa.getIngrediente();

            Posto posto = postoDAO.get(postoId);

            if (ingrediente == null) {
                tarefa.setEstado(EstadoTarefa.EM_PROCESSAMENTO);
                tarefaDAO.put(tarefaId, tarefa);
                return true;
            }

            String ingredienteNome = ingrediente.getNomeIngrediente();
            Integer stock = posto.getStock().get(ingredienteNome);

            if (stock == null || stock <= 0) {
                tarefa.setEstado(EstadoTarefa.EM_ESPERA);
                tarefaDAO.put(tarefaId, tarefa);
            } else {
                posto.getStock().put(ingredienteNome, stock - 1);
                postoDAO.put(postoId, posto);

                tarefa.setEstado(EstadoTarefa.EM_PROCESSAMENTO);
                tarefaDAO.put(tarefaId, tarefa);
            }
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
                OpcoesTarefa opcao = opcoesTarefaDAO.get(ingrediente.getNomeIngrediente());

                if (opcao == null) {
                    throw new Exception("Não existe opção de tarefa para ingrediente: "
                            + ingrediente.getNomeIngrediente());
                }

                Tarefa tarefa = new Tarefa(
                        opcao.getDuracao(),
                        opcao.getDescricao(),
                        opcao.getTipoPosto(),
                        ingrediente,
                        pedido,
                        EstadoTarefa.A_FAZER,
                        false);

                int postoId = getPostoPorTipo(opcao.getTipoPosto());

                Posto posto = postoDAO.get(postoId);
                posto.addTarefa(tarefa);
                postoDAO.put(postoId, posto);
            }

            OpcoesTarefa entrega = opcoesTarefaDAO.get("Entrega");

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
                    true);

            int postoEntrega = getPostoPorTipo(entrega.getTipoPosto());

            Posto posto = postoDAO.get(postoEntrega);
            posto.addTarefa(tarefaEntrega);
            postoDAO.put(postoEntrega, posto);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao distribuir tarefas pelos postos", e);
        }
    }

    @Override
    public void terminarTarefa(int idPosto, int idTarefa) {
        try {
            Tarefa tarefa = tarefaDAO.get(idTarefa);
            Pedido pedido = tarefa.getPedido();
            boolean isUltima = tarefa.isUltima();

            tarefa.setEstado(EstadoTarefa.CONCLUIDA);
            tarefaDAO.put(idTarefa, tarefa);

            Posto posto = postoDAO.get(idPosto);
            removerTarefaDoPosto(posto, idTarefa);
            postoDAO.put(idPosto, posto);

            // If last task, update pedido hora_fim
            if (isUltima) {
                pedido.setHoraFim(java.time.LocalDateTime.now());
                pedidoDAO.put(pedido.getId(), pedido);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao terminar tarefa", e);
        }
    }

    @Override
    public String getNotaPedido(int idTarefa) {
        try {
            return tarefaDAO.get(idTarefa).getPedido().getNota();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter nota pedido", e);
        }
    }

    private int getPostoPorTipo(String tipoPosto) throws Exception {
        List<Integer> postosIds = new ArrayList<>();

        for (Integer id : postoDAO.keySet()) {
            Posto posto = postoDAO.get(id);
            if (posto != null && tipoPosto.equals(posto.getDescricao())) {
                postosIds.add(id);
            }
        }

        if (postosIds.isEmpty()) {
            return -1;
        }

        int randomIndex = new Random().nextInt(postosIds.size());
        return postosIds.get(randomIndex);
    }

    private void removerTarefaDoPosto(Posto posto, int tarefaId) {
        Queue<Tarefa> aFazer = posto.getAFazer();
        aFazer.removeIf(t -> t.getId() == tarefaId);
        posto.setAFazer(aFazer);

        Queue<Tarefa> emEspera = posto.getEmEspera();
        emEspera.removeIf(t -> t.getId() == tarefaId);
        posto.setEmEspera(emEspera);

        if (posto.getARealizar() != null && posto.getARealizar().getId() == tarefaId) {
            posto.setARealizar(null);
        }
    }
}