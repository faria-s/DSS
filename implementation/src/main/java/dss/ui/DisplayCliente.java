package dss.ui;

import dss.buisness.LNFacade;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DisplayCliente  implements Runnable{
    private final LNFacade ln;

    public DisplayCliente(LNFacade ln){
        this.ln = ln;
    }

    public void showDisplayInicial(int pedido) {
        if (pedido == -1) {
            pedido = ln.criarPedido();
        }

        final int pedidoId = pedido;

        Display menuInicial = new Display("Bem Vindo", true);

        menuInicial.addOption("Menus Predefinidos", () -> showMenus(pedidoId));
        menuInicial.addOption("Produtos", () -> showProdutos(pedidoId));
        menuInicial.addOption("Selecionar Alergénios", this::selecionaAlergenios);
        menuInicial.addOption("Adicionar Nota", () -> showNota(pedidoId));
        menuInicial.addOption("Avançar Pagamento", ()-> showPagamento(pedidoId));

        menuInicial.display();
    }

    public void showMenus(int idPedido){
        List<String> menus = ln.menusDisponiveis();
        Display menusDisponiveis = new Display("Menus Predefinidos", true);

        for (String menu : menus){
            menusDisponiveis.addOption(menu, () ->selecionaPratoPrincipal(idPedido,menu));
        }

        menusDisponiveis.display();
    }

    public void showProdutos(int idPedido){
        List<String> produtos = ln.produtosDisponiveis();
        Display produtosDisponiveis = new Display("Produtos", true);

        for(String produto : produtos){
            produtosDisponiveis.addOption(produto, () -> selecionaIngredientes(idPedido,produto, 0, -1, produto));
        }

        produtosDisponiveis.display();
    }

    public void selecionaAlergenios(){

    }



    public void selecionaIngredientes(int idPedido, String produto, int isMenuStage, int idMenu, String menu){
        List<String> ingredientes = ln.ingredientesDisponiveis(produto);
        Map<String, String> novosIngredientes = new HashMap<>();

        Display ingredientesDisponiveis = new Display("Ingredientes", false);

        for (String ingrediente : ingredientes) {
            novosIngredientes.put(
                    ingrediente,
                    ln.getConfecaoDefault(ingrediente)
            );

            ingredientesDisponiveis.addOption(
                    "Modificar Confeção: " + ingrediente,
                    () -> selecionaOpcoesConfecao(ingrediente, novosIngredientes)
            );
        }

        switch (isMenuStage){
            case 0: // produto sem ser menu
                    ingredientesDisponiveis.addOption("Adiconar ao Pedido",() -> {
                        ln.adicionarProdutoAoPedido(produto,novosIngredientes,idPedido);
                        showDisplayInicial(idPedido);
                    });
                break;

            case 1: // pratoPrincipal
                ingredientesDisponiveis.addOption("Escolher Acompanhamento" , () -> {
                    ln.adicionarPratoPrincipalMenu(produto, novosIngredientes, idMenu);
                    selecionaAcompanhamento(idMenu,menu, idMenu);
                }
                );
                break;

            case 2: //Acompanhamento
                ingredientesDisponiveis.addOption("Escolher Bebida" , () -> {
                    ln.adicionarAcompanhamentoMenu(produto, novosIngredientes, idMenu);
                    selecionaBebida(idMenu,menu, idMenu);
                });
                break;

            case 3: //
                ingredientesDisponiveis.addOption("Adicionar ao Pedido " , () -> {
                    ln.adicionarBebidaMenu(produto,novosIngredientes,idMenu);
                    showDisplayInicial(idPedido);
                });
                break;

            default:
                break;

        }


        ingredientesDisponiveis.display();
    }

    public void selecionaPratoPrincipal(int idPedido, String pratoPrincipal){
        int idMenu = ln.criarMenu(idPedido);
        selecionaIngredientes(idPedido, pratoPrincipal, 1, idMenu, pratoPrincipal);
    }

    public void selecionaAcompanhamento(int idPedido, String  pratoPrincipal,int idMenu){
        List<String> acompanhamentos = ln.acompanhamentosDisponiveis(pratoPrincipal);
        Display acompanhamentosDisponiveis = new Display("Acompanhamentos", false);

        for(String produto : acompanhamentos){
            acompanhamentosDisponiveis.addOption(produto, () -> selecionaIngredientes(idPedido, produto, 2, idMenu, pratoPrincipal));
        }

        acompanhamentosDisponiveis.display();
    }

    public void selecionaBebida(int idPedido, String menu, int idMenu){
        List<String> bebidas = ln.bebidasDisponiveis(menu);
        Display bebidasDisponiveis = new Display("Bebidas", false);

        for(String produto : bebidas){
            bebidasDisponiveis.addOption(produto, () -> selecionaIngredientes(idPedido, produto, 3, idMenu, menu));
        }

        bebidasDisponiveis.display();
    }

    public void selecionaOpcoesConfecao(String ingrediente, Map<String, String> novosIngredientes) {
        List<String> opcoesConfecao = ln.opcoesConfecaoDisponiveis(ingrediente);
        Display confecao = new Display("Opcoes Confeção", false);

        for (String opcao : opcoesConfecao) {
            confecao.addOptionOnce(opcao, () -> {
                novosIngredientes.put(ingrediente, opcao);
            });
        }

        confecao.display();
    }

    public void showPagamento(int idPedido){
        Display pagamento = new Display("Total a pagar" + ln.getTotalPagar(), false);
        pagamento.addOption("MB WAY" , () -> showMbWay(idPedido));
        pagamento.addOption("Multibanco", () -> showMultibanco(idPedido));
        pagamento.addOption("Dinheiro", () -> showDinheiro(idPedido));
        pagamento.display();
    }

    public void showMbWay(int idPedido){
        Display mbWay = new Display("Metodo Pagamento", false);

        mbWay.addInfoLine(
                "        ##############    ##    ##  ##############\n" +
                "        ##          ##  ##    ##    ##          ##\n" +
                "        ##  ######  ##    ##        ##  ######  ##\n" +
                "        ##  ######  ##  ##    ##    ##  ######  ##\n" +
                "        ##  ######  ##      ######  ##  ######  ##\n" +
                "        ##          ##  ######  ##  ##          ##\n" +
                "        ##############  ##  ##  ##  ##############\n" +
                "                            ######\n" +
                "        ##########  ########    ####  ##  ##  ##\n" +
                "        ##########    ##  ##    ##############  ##\n" +
                "        ##    ##    ##  ##    ##  ####    ######\n" +
                "                ##      ##  ##    ##    ######\n" +
                "        ####  ##########  ######  ####          ##\n" +
                "                        ##  ##  ##        ##\n" +
                "        ##############  ####    ##  ##      ####\n" +
                "        ##          ##    ##########  ##  ####\n" +
                "        ##  ######  ##  ##      ##  ####      ####\n" +
                "        ##  ######  ##  ####      ##########\n" +
                "        ##  ######  ##  ######  ##    ##    ##\n" +
                "        ##          ##  ####    ####    ######\n" +
                "        ##############  ##########  ##  ##    ##"
        );


        mbWay.addOption("Pagar", () -> showEntrega(idPedido) );
        mbWay.display();
    }

    public void showMultibanco(int idPedido){
        int tentativas = 3;
        boolean acertou = false;

        while(tentativas > 0 && !acertou){
            int multibanco = new InputDisplay<>("Digite Pin (1234)", Integer.class).display();

            if(multibanco == 1234)
                acertou = true;
            else{
                System.out.println("Pin Incorreto");
                tentativas--;
            }
        }

        if(tentativas == 0){
            System.out.println("Pin Incorreto. Pedido Cancelado");
            System.exit(0);
        }
        else{
            showEntrega(idPedido);
        }

    }

    public void showDinheiro(int idPedido){
        Display dinheiro= new Display("Pagamento Dinheiro", false);

        dinheiro.addInfoLine("Dirija-se ao Blacão de pagamento");
        dinheiro.addInfoLine("Ticket: " + idPedido);
        dinheiro.addOption("Pagar Blacão", ()-> showEntrega(idPedido));
        dinheiro.display();
    }

    public void showEntrega(int idPedido){
        Display entrega = new Display("Selecione Entrega", false);
        entrega.addInfoLine("Pagamento Efetuado com sucesso");

        entrega.addOption("Take Away", ()->{
            ln.defineEntrega("Take Away");
            showTalao();
        });
        entrega.addOption("Balcão", ()->{
            ln.defineEntrega("Balcão");
            showTalao();
        });
        entrega.display();
    }

    public void showNota(int idPedido){
        String nota = new InputDisplay<>("Digite nota", String.class).display();
        ln.adicionarNotaAoPedido(nota);
        showDisplayInicial(idPedido);
    }

    public void showTalao(){
        Display talao = new Display("Talão", false);
        talao.addInfoLine(ln.getTalao());
        talao.addOption("Novo Pedido", this);
        talao.addOption("Sair", ()->System.exit(0));
        talao.display();
    }

    public void run(){
        showDisplayInicial(-1);
    }
}
