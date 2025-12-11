package dss.buisness;

import java.util.List;

public interface ILNFacade {
    void criarPedido();
    void adicionarProdutoAoPedido(String produto, String opcaoConfecao, int idPedido);
    List<String> criaNovasPropostasMenuAlergenio(String alergenio);
    List<String> criaNovasPropostasProdutoAlergenio(String alergenio);
    void adicionarMenuAoPedido(String bebida, String acompanhamento, String menu, int idPedido);
    void adicionarNotaAoPedido(String nota, int idPedido);
    Boolean modificarMenu(String menu, int idPedido);
    int pagarPedido(int idPedido);
    void apagarPedido(int idPedido);

    List<String> listaTarefasPorPostos(int idPosto);
    boolean realizarTarefa(int idPosto, int idTarefa);
    boolean concluirTarefa(int idPosto, int idTarefa);
    boolean adiarTarefa(int idPosto, int idTarefa);
    boolean pedirIngrediente(int idPostos);

    List<String> calculaEstatisticas();
    boolean autenticaAdministrador(String Admin, String password);
    String enviaMensagem(String mensagem, String admin);
}
