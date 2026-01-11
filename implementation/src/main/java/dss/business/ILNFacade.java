package dss.business;


import java.util.List;
import java.util.Map;

public interface ILNFacade {
    boolean criarPedido();
    void adicionarProdutoAoPedido(String produto, Map<String,String> novosIngredientes);

    void adicionarAcompanhamentoMenu(String produto,
                                     Map<String, String> ingredientes,
                                     int idMenu);

    void adicionarBebidaMenu(String produto,
                             Map<String, String> ingredientes,
                             int idMenu);

    List<String> criaNovasPropostasMenuAlergenio(List<String> alergenio);
    List<String> criaNovasPropostasProdutoAlergenio(List<String> alergenio);

    void adicionarNotaAoPedido(String nota);


    void adicionarPratoPrincipalMenu(String produto,
                                            Map<String, String> ingredientes,
                                            int idMenu);
    List<Integer> listaTarefasAFazer(int idPosto);

    boolean adiarTarefa(int idTarefa, int idPosto);

    String enviaMensagem(String mensagem, String admin);
    String getConfecaoDefault(String ingrediente);

    float getTotalPagar();

    void defineEntrega(String string);

    String getTalao();

    void submetePedido();

    boolean authFuncionario(String nr, String pass);
    boolean authGerente(String nr, String pass);
    boolean authAdmin(String nr, String pass);

    int getPostoFuncionario(String nr);

    String getTarefaDescricao(int tarefa);

    String getNotaPedidoTarefa(int idTarefa);

    int getRestauranteGerente(String nr);

    List<Integer> getRestaurantes();

    float getFaturacao(int nr);

    String getNomeRestaurante(int nr);

    String getAdminName(String nr);
}
