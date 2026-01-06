package dss.business;

import dss.business.SubAdministracao.GesAdministracaoFacade;
import dss.business.SubAdministracao.IGesAdministracao;
import dss.business.SubPedido.GesPedidoFacade;
import dss.business.SubPedido.IGesPedido;
import dss.business.SubPedido.Pedido;
import dss.business.SubTarefa.GesTarefaFacade;
import dss.business.SubTarefa.IGesTarefa;
import dss.business.subUtilizadores.GesUtilizadoresFacade;
import dss.business.subUtilizadores.IGesUtilizadores;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class LNFacade implements ILNFacade{
    private final IGesPedido        ssPedidos;
    private final IGesAdministracao ssAdministracao;
    private final IGesTarefa      ssTarefas;
    private final IGesUtilizadores ssUtilizadores;

    public LNFacade() {
        this.ssPedidos      = new GesPedidoFacade();
        this.ssAdministracao = new GesAdministracaoFacade();
        this.ssTarefas      = new GesTarefaFacade();
        this.ssUtilizadores  = new GesUtilizadoresFacade();
    }

    public boolean criarPedido() {
         return this.ssPedidos.criarPedido();
    }

    public int criarMenu(){
        return this.ssPedidos.criarMenu();
    }

    public void adicionarProdutoAoPedido(String produto, Map<String,String> novosIngredientes) {
        this.ssPedidos.adicionarProdutoAoPedido(produto,novosIngredientes);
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

    public List<String> criaNovasPropostasMenuAlergenio(List<String> alergenio) {
        return this.ssPedidos.criaNovasPropostasMenu(alergenio);
    }

    public List<String> criaNovasPropostasProdutoAlergenio(List<String> alergenio) {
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

    public List<Integer> listaTarefasAFazer(int idPosto) {
        return this.ssTarefas.listaTarefasAFazerPorPosto(idPosto);
    }

    public List<Integer> listaTarefasEmEspera(int idPosto) {
        return this.ssTarefas.listaTarefasEmEsperaPorPosto(idPosto);
    }

    public boolean realizarTarefa(int idPosto, int idTarefa) {
        return false;
    }

    public boolean concluirTarefa(int idPosto, int idTarefa) {
        return this.ssTarefas.concluirTarefa(idPosto, idTarefa);
    }

    public boolean adiarTarefa(int idTarefa) {
        return this.ssTarefas.adiarTarefa(idTarefa);
    }

    public boolean pedirIngrediente( int idTarefa) {
        return this.ssTarefas.pedirIngrediente( idTarefa );
    }

    public List<String> calculaEstatisticasTodosRestaurantes() {
        return this.ssAdministracao.calculaEstatisticasTodosRestaurantes();
    }

    public float calcularFaturacao(int nrRestaurante){
        return this.ssAdministracao.calculaFaturacao(nrRestaurante);
    }

    public Duration getMediaPedido(int nrRestaurante){
        return this.ssAdministracao.mediaPedido(nrRestaurante);
    }

    @Override
    public String enviaMensagem(String mensagem, String admin){
        return this.ssAdministracao.enviaMensagem(mensagem,admin);
    }

    public String getConfecaoDefault(String ingrediente) {
        return this.ssPedidos.getConfecaoDefault(ingrediente);
    }

    public void terminarTarefa(int idPosto, int idTarefa){
        this.ssTarefas.terminarTarefa(idPosto, idTarefa);
    }

    public boolean comecarTarefa(int idTarefa, int idPosto){
         return this.ssTarefas.comecarTarefa(idTarefa, idPosto);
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

    @Override
    public void submetePedido(){
        Pedido pedido= this.ssPedidos.submetePedido();
        this.ssTarefas.submeteTarefas(pedido);
    }

    @Override
    public boolean authFuncionario(String nr, String pass){
        return this.ssUtilizadores.authFuncionario(nr, pass);
    }

    public boolean authGerente(String nr, String pass){
        return this.ssUtilizadores.authGerente(nr,pass);
    }

    public boolean authAdmin(String nr, String pass){
        return this.ssUtilizadores.authAdmin(nr,pass);
    }

    @Override
    public int getPostoFuncionario(String nr){
        return this.ssUtilizadores.getPostoFuncionario(nr);
    }

    @Override
    public String getTarefaDescricao(int tarefa) {
        return this.ssTarefas.getTarefaDescricao(tarefa);
    }

    @Override
    public String getNotaPedidoTarefa(int idTarefa){
        return this.ssTarefas.getNotaPedido(idTarefa);
    }

    @Override
    public int getRestauranteGerente(String nr){
        return this.ssUtilizadores.getRestauranteGerente(nr);
    }

    @Override
    public List<Integer> getRestaurantes(){
        return this.ssAdministracao.getRestaurantesIds();
    }

    @Override
    public float getFaturacao(int nr){
        return this.ssAdministracao.calculaFaturacao(nr);
    }

    @Override
    public String getNomeRestaurante(int nr){
        return this.ssAdministracao.getNomeRestaurante(nr);
    }

    @Override
    public String getAdminName(String nr){
        return this.ssUtilizadores.getAdminName(nr);
    }

}
