package dss.ui;

import dss.business.LNFacade;

public class Interface implements Runnable {
    private final LNFacade LNFacade = new LNFacade();
    private String modoOperacao;

    public Interface(String args) {
        this.modoOperacao = args;
    }

    public void run() {
        if (modoOperacao.equals("cliente"))
            new DisplayCliente(LNFacade).run();
        else if (modoOperacao.equals("funcionario"))
            new DisplayFuncionario(LNFacade).run();
        else if (modoOperacao.equals("estatisticas"))
            new DisplayEstatisticas(LNFacade).run();
    }
}