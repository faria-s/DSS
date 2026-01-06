package dss.business.SubPedido;


import java.util.List;
import java.util.Map;

public interface IGesPedido {
    boolean criarPedido();
    int criarMenu();

    void adicionarProdutoAoPedido(String produto, Map<String, String> novosIngredientes);

    void adicionarPratoPrincipalMenu(String produto, Map<String, String> ingredientes, int idMenu);

    void adicionarAcompanhamentoMenu(String produto, Map<String, String> ingredientes, int idMenu);

    void adicionarBebidaMenu(String produto, Map<String, String> ingredientes, int idMenu);

    void adicionarMenuAoPedidoDAO(String bebida, String acompanhamento, String menu, int idPedido);

    void adicionarNotaAoPedido(String nota);
    List<String> criaNovasPropostasProduto(List<String> alergenio);

    void defineEntrega(String entrega);

    List<String> criaNovasPropostasMenu(List<String> alergenio);

    List<String> getMenusDisponiveis();

    String getConfecaoDefault(String Ingrediente);

    List<String> getProdutosDisponiveis();
    List<String> getIngredientesDisponiveis(String produto);
    List<String> getOpcoesConfecaoDisponiveis(String ingrediente);
    List<String> getAcompanhamentoDisponiveis(String menu);
    List<String> getBebidasDisponiveis(String menu);

    Boolean modificarMenu(String menu, int idPedido);
    int pagarPedido(int idPedido);
    void apagarPedido(int idPedido);

    float getTotalPagar();

    String getTalao();

    Pedido submetePedido();
}
