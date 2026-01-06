package dss.ui;

import dss.business.LNFacade;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DisplayCliente  implements Runnable{
    private final LNFacade ln;
    List<String> alergenios = new ArrayList<>();

    public DisplayCliente(LNFacade ln){
        this.ln = ln;
    }

    public void showDisplayInicial(boolean pedido) {
        if (pedido == false) {
            pedido = ln.criarPedido();
        }

        final boolean pedidoId = pedido;

        Display menuInicial = new Display("Bem Vindo", true);

        menuInicial.addOption("Menus Predefinidos", () -> showMenus(pedidoId));
        menuInicial.addOption("Produtos", () -> showProdutos(pedidoId));
        menuInicial.addOption("Selecionar Alergénios", this::selecionaAlergenios);
        menuInicial.addOption("Adicionar Nota", () -> showNota(pedidoId));
        menuInicial.addOption("Avançar Pagamento", ()-> showPagamento(pedidoId));

        menuInicial.display();
    }

    public void showMenus(boolean idPedido){
        List<String> menus;
        if (!alergenios.isEmpty()){
            menus = ln. criaNovasPropostasMenuAlergenio(alergenios);
        }
        else{
            menus = ln.menusDisponiveis();
        }
        Display menusDisponiveis = new Display("Menus Predefinidos", true);

        for (String menu : menus){
            menusDisponiveis.addOption(menu, () ->selecionaPratoPrincipal(idPedido,menu));
        }

        menusDisponiveis.display();
    }

    public void showProdutos(boolean idPedido){
        List<String> produtos ;
        if (!alergenios.isEmpty()){
            produtos = ln. criaNovasPropostasMenuAlergenio(alergenios);
        }
        else{
            produtos = ln.produtosDisponiveis();
        }


        Display produtosDisponiveis = new Display("Produtos", true);

        for(String produto : produtos){
            produtosDisponiveis.addOption(produto, () -> selecionaIngredientes(idPedido,produto, 0, -1, produto));
        }

        produtosDisponiveis.display();
    }

    public void selecionaAlergenios(){
        boolean exit = false;

        while(!exit){
           String opcao = new InputDisplay<>("Escreva Alergenico (exit para sair)", String.class).display();
           if (opcao.equals("exit")){
               exit = true;
               break;
           }
           alergenios.add(opcao);
        }

        showDisplayInicial(true);
    }



    public void selecionaIngredientes(boolean idPedido, String produto, int isMenuStage, int idMenu, String menu){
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
                        ln.adicionarProdutoAoPedido(produto,novosIngredientes);
                        showDisplayInicial(true);
                    });
                break;

            case 1: // pratoPrincipal
                ingredientesDisponiveis.addOption("Escolher Acompanhamento" , () -> {
                    ln.adicionarPratoPrincipalMenu(produto, novosIngredientes, idMenu);
                    selecionaAcompanhamento(idPedido,menu, idMenu);
                }
                );
                break;

            case 2: //Acompanhamento
                ingredientesDisponiveis.addOption("Escolher Bebida" , () -> {
                    ln.adicionarAcompanhamentoMenu(produto, novosIngredientes, idMenu);
                    selecionaBebida(idPedido,menu, idMenu);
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

    public void selecionaPratoPrincipal(boolean idPedido, String pratoPrincipal){
        int idMenu = ln.criarMenu();
        selecionaIngredientes(idPedido, pratoPrincipal, 1, idMenu, pratoPrincipal);
    }

    public void selecionaAcompanhamento(boolean idPedido, String  pratoPrincipal,int idMenu){
        List<String> acompanhamentos = ln.acompanhamentosDisponiveis(pratoPrincipal);
        Display acompanhamentosDisponiveis = new Display("Acompanhamentos", false);

        for(String produto : acompanhamentos){
            acompanhamentosDisponiveis.addOption(produto, () -> selecionaIngredientes(idPedido, produto, 2, idMenu, pratoPrincipal));
        }

        acompanhamentosDisponiveis.display();
    }

    public void selecionaBebida(boolean idPedido, String menu, int idMenu){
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

    public void showPagamento(boolean idPedido){
        Display pagamento = new Display("Total a pagar" + ln.getTotalPagar(), false);
        pagamento.addOption("MB WAY" , () -> showMbWay(idPedido));
        pagamento.addOption("Multibanco", () -> showMultibanco(idPedido));
        pagamento.addOption("Dinheiro", () -> showDinheiro(idPedido));
        pagamento.display();
    }

    public void showMbWay(boolean idPedido){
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

    public void showMultibanco(boolean idPedido){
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

    public void showDinheiro(boolean idPedido){
        Display dinheiro= new Display("Pagamento Dinheiro", false);

        dinheiro.addInfoLine("Dirija-se ao Blacão de pagamento");
        dinheiro.addInfoLine("Ticket: " + idPedido);
        dinheiro.addOption("Pagar Blacão", ()-> showEntrega(idPedido));
        dinheiro.display();
    }

    public void showEntrega(boolean idPedido){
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

    public void showNota(boolean idPedido){
        String nota = new InputDisplay<>("Digite nota", String.class).display();
        ln.adicionarNotaAoPedido(nota);
        showDisplayInicial(true);
    }

    public void showTalao(){
        Display talao = new Display("Talão", false);
        talao.addInfoLine(ln.getTalao());
        ln.submetePedido();
        talao.addOption("Sair", ()->System.exit(0));
        talao.display();
    }

    public void run(){
        showDisplayInicial(false);
    }
}
