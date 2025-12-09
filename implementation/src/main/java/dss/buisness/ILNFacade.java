package dss.buisness;

import java.util.List;

public interface ILNFacade {
    boolean criarPedido();
    Boolean adicionarProdutoAoPedido(String produto, int quantidade, int idPedido);
    List<String> criaNovasPropostasAlergenio(String alergenio);
    Boolean adicionarOpcaoConfecaoProduto(String produto);
    Boolean adicionarMenuAoPedido(String bebida, String acompanhamento, String menu, int idPedido);
    Boolean adicionarNotaAoPedido(String nota, int idPedido);
    Boolean modificarMenu(String menu, int idPedido);
    Boolean apagarPedido(int idPedido);
    Boolean realizaPedido(int idPedido);

    List<String> listaTarefasPorPostos(int idPosto);
    boolean realizarTarefa(int idPosto, int idTarefa);
    boolean concluirTarefa(int idPosto, int idTarefa);
    boolean adiarTarefa(int idPosto, int idTarefa);
    boolean pedirIngrediente(int idPostos);

    List<String> calculaEstatisticas();
    boolean autenticaAdministrador(String Admin, String password);
    String enviaMensagem(String mensagem, String admin);
}
