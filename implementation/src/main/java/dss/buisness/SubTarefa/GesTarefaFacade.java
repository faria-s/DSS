package dss.buisness.SubTarefa;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GesTarefaFacade implements IGesTarefa {
    private Map<String, tarefa> tarefas;

    public GesTarefaFacade() {
        this.tarefas = null;
    }

    public List<String> listaTarefasPorPostos(int idPosto) {
        // TODO: Implementar
        return new ArrayList<>();
    }

    public boolean realizarTarefa(int idPosto, int idTarefa) {
        // TODO: Implementar
        return false;
    }

    public boolean concluirTarefa(int idPosto, int idTarefa) {
        // TODO: Implementar
        return false;
    }

    public boolean adiarTarefa(int idPosto, int idTarefa) {
        // TODO: Implementar
        return false;
    }

    public boolean pedirIngrediente(int idPostos) {
        // TODO: Implementar
        return false;
    }


}
