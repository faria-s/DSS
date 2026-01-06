package dss.business;


import java.util.List;
import java.util.Map;

public interface ILNFacade {
    boolean criarPedido();
    public void adicionarProdutoAoPedido(String produto, Map<String,String> novosIngredientes);

    void adicionarAcompanhamentoMenu(String produto,
                                     Map<String, String> ingredientes,
                                     int idMenu);

    void adicionarBebidaMenu(String produto,
                             Map<String, String> ingredientes,
                             int idMenu);

    List<String> criaNovasPropostasMenuAlergenio(List<String> alergenio);
    List<String> criaNovasPropostasProdutoAlergenio(List<String> alergenio);
    void adicionarMenuAoPedidoDAO(String bebida, String acompanhamento, String menu, int idPedido);

    void adicionarNotaAoPedido(String nota);

    Boolean modificarMenu(String menu, int idPedido);
    int pagarPedido(int idPedido);
    void apagarPedido(int idPedido);

    public void adicionarPratoPrincipalMenu(String produto,
                                            Map<String, String> ingredientes,
                                            int idMenu);
    List<Integer> listaTarefasAFazer(int idPosto);
    boolean realizarTarefa(int idPosto, int idTarefa);
    boolean concluirTarefa(int idPosto, int idTarefa);
    boolean adiarTarefa(int idTarefa);
    boolean pedirIngrediente( int idTarefa);

    List<String> calculaEstatisticasTodosRestaurantes();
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
