package dss.buisness.SubTarefa;

import java.util.List;

public interface IGesTarefa {
    public List<String> listaTarefasPorPostos(int idPosto);
    public boolean realizarTarefa(int idPosto, int idTarefa);
    public boolean concluirTarefa(int idPosto, int idTarefa);
    public boolean adiarTarefa(int idPosto, int idTarefa);
    public boolean pedirIngrediente(int idPostos);
}
