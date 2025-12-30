package dss.buisness;


import java.util.List;
import java.util.Map;

public interface ILNFacade {
    int criarPedido();
    public void adicionarProdutoAoPedido(String produto, Map<String,String> novosIngredientes, int idPedido);

    void adicionarAcompanhamentoMenu(String produto,
                                     Map<String, String> ingredientes,
                                     int idMenu);

    void adicionarBebidaMenu(String produto,
                             Map<String, String> ingredientes,
                             int idMenu);

    List<String> criaNovasPropostasMenuAlergenio(String alergenio);
    List<String> criaNovasPropostasProdutoAlergenio(String alergenio);
    void adicionarMenuAoPedidoDAO(String bebida, String acompanhamento, String menu, int idPedido);

    void adicionarNotaAoPedido(String nota);

    Boolean modificarMenu(String menu, int idPedido);
    int pagarPedido(int idPedido);
    void apagarPedido(int idPedido);

    public void adicionarPratoPrincipalMenu(String produto,
                                            Map<String, String> ingredientes,
                                            int idMenu);
    List<String> listaTarefasPorPostos(int idPosto);
    boolean realizarTarefa(int idPosto, int idTarefa);
    boolean concluirTarefa(int idPosto, int idTarefa);
    boolean adiarTarefa(int idPosto, int idTarefa);
    boolean pedirIngrediente(int idPostos, int idTarefa);

    List<String> calculaEstatisticasTodosRestaurantes() throws Exception;
    boolean autenticaAdministrador(String Admin, String password);
    String enviaMensagem(String mensagem, String admin);
    boolean autenticaGerente(String gerente, String password);
    String getConfecaoDefault(String ingrediente);

    float getTotalPagar();

    void defineEntrega(String string);

    String getTalao();
}
