package dss.buisness;

import dss.buisness.SubAdministracao.GesAdministracaoFacade;
import dss.buisness.SubAdministracao.IGesAdministracao;
import dss.buisness.SubPedido.GesPedidoFacade;
import dss.buisness.SubPedido.IGesPedido;
import dss.buisness.SubTarefa.GesTarefaFacade;
import dss.buisness.SubTarefa.IGesTarefa;

import java.util.List;
import java.util.Map;

public class LNFacade implements ILNFacade{
    private final IGesPedido        ssPedidos;
    private final IGesAdministracao ssAdministracao;
    private final IGesTarefa      ssTarefas;

    public LNFacade() {
        this.ssPedidos      = new GesPedidoFacade();
        this.ssAdministracao = new GesAdministracaoFacade();
        this.ssTarefas      = new GesTarefaFacade();
    }

    public int criarPedido() {
         return this.ssPedidos.criarPedido();
    }

    public int criarMenu(int idPedido){
        return this.ssPedidos.criarMenu(idPedido);
    }

    public void adicionarProdutoAoPedido(String produto, Map<String,String> novosIngredientes, int idPedido) {
        this.ssPedidos.adicionarProdutoAoPedido(produto,novosIngredientes, idPedido);
    }

    public void adicionarPratoPrincipalMenu(String produto,
                                            Map<String, String> ingredientes,
                                            int idMenu)  {
        this.ssPedidos.adicionarPratoPrincipalMenu(produto,ingredientes,idMenu);
    }

    @Override
    public void adicionarAcompanhamentoMenu(String produto,
                                            Map<String, String> ingredientes,
                                            int idMenu)  {
        this.ssPedidos.adicionarAcompanhamentoMenu(produto,ingredientes,idMenu);
    }

    @Override
    public void adicionarBebidaMenu(String produto,
                                    Map<String, String> ingredientes,
                                    int idMenu)  {
        this.ssPedidos.adicionarBebidaMenu(produto,ingredientes,idMenu);
    }

    public List<String> criaNovasPropostasMenuAlergenio(String alergenio) {
        return this.ssPedidos.criaNovasPropostasMenu(alergenio);
    }

    public List<String> criaNovasPropostasProdutoAlergenio(String alergenio) {
        return this.ssPedidos.criaNovasPropostasProduto(alergenio);
    }

    public void adicionarMenuAoPedidoDAO(String bebida, String acompanhamento, String menu, int idPedido) {
        this.ssPedidos.adicionarMenuAoPedidoDAO(bebida, acompanhamento, menu, idPedido);
    }

    public void adicionarNotaAoPedido(String nota) {
       this.ssPedidos.adicionarNotaAoPedido(nota);
    }

    public Boolean modificarMenu(String menu, int idPedido) {
        return this.ssPedidos.modificarMenu(menu, idPedido);
    }

    public int pagarPedido(int idPedido) {
        return this.ssPedidos.pagarPedido(idPedido);
    }

    public void apagarPedido(int idPedido) {
        this.ssPedidos.apagarPedido(idPedido);
    }

    public List<String> menusDisponiveis(){
        return this.ssPedidos.getMenusDisponiveis();
    }

    public List<String> produtosDisponiveis(){
        return this.ssPedidos.getProdutosDisponiveis();
    }

    public List<String> ingredientesDisponiveis(String produto){
        return this.ssPedidos.getIngredientesDisponiveis(produto);
    }

    public List<String> opcoesConfecaoDisponiveis(String ingrediente){
        return this.ssPedidos.getOpcoesConfecaoDisponiveis(ingrediente);
    }

    public List<String> acompanhamentosDisponiveis(String menu){
        return this.ssPedidos.getAcompanhamentoDisponiveis(menu);
    }

    public List<String> bebidasDisponiveis(String menu){
        return this.ssPedidos.getBebidasDisponiveis(menu);
    }

    public List<String> listaTarefasPorPostos(int idPosto) {
        return this.ssTarefas.listaTarefasPorPostos(idPosto);
    }

    @Override
    public boolean realizarTarefa(int idPosto, int idTarefa) {
        return false;
    }

    public boolean concluirTarefa(int idPosto, int idTarefa) {
        return this.ssTarefas.concluirTarefa(idPosto, idTarefa);
    }

    public boolean adiarTarefa(int idPosto, int idTarefa) {
        return this.ssTarefas.adiarTarefa(idPosto, idTarefa);
    }

    public boolean pedirIngrediente(int idPostos, int idTarefa) {
        return this.ssTarefas.pedirIngrediente(idPostos, idTarefa );
    }

    public List<String> calculaEstatisticasTodosRestaurantes() throws Exception {
        return this.ssAdministracao.calculaEstatisticasTodosRestaurantes();
    }

    public boolean autenticaAdministrador(String Admin, String password){
        return this.ssAdministracao.autenticaAdministrador(Admin,password);
    }

    public String enviaMensagem(String mensagem, String admin){
        return this.ssAdministracao.enviaMensagem(mensagem,admin);
    }

    public String getConfecaoDefault(String ingrediente) {
        return this.ssPedidos.getConfecaoDefault(ingrediente);
    }

    public boolean autenticaGerente(String gerente, String password){
        return this.ssAdministracao.autenticaGerente(gerente,password);
    }

    @Override
    public float getTotalPagar(){
        return this.ssPedidos.getTotalPagar();
    }

    @Override
    public void defineEntrega(String entrega){
        this.ssPedidos.defineEntrega(entrega);
    }

    @Override
    public String getTalao(){
        return ssPedidos.getTalao();
    }


}
