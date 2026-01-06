package dss.business.SubTarefa;

import dss.business.SubPedido.Pedido;

import java.util.List;

public interface IGesTarefa {
    List<Integer> listaTarefasAFazerPorPosto(int idPosto);

    List<Integer> listaTarefasEmEsperaPorPosto(int idPosto);

    String getTarefaDescricao(int tarefaId);

    boolean concluirTarefa(int idPosto, int idTarefa);
    boolean adiarTarefa(int idTarefa);
    boolean pedirIngrediente(int idTarefa);

    boolean existePosto(int id);

    boolean comecarTarefa(int idTarefa, int idPosto);


    void terminarTarefa(int idPosto, int idTarefa);


    void submeteTarefas(Pedido pedido);

    String getNotaPedido(int idTarefa);
}
