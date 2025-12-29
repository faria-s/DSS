package dss.ui;

import dss.buisness.LNFacade;

public class Interface implements Runnable {
    private final LNFacade LNFacade = new LNFacade();
    private String modoOperacao; // cliente, 2 = gerente loja, 3 = admin

    public Interface(String args) {
        this.modoOperacao = args;
    }

    public void run() {
        if (modoOperacao.equals("cliente"))
            new DisplayCliente(LNFacade).run();
     //   else if (modoOperacao.equals("gerente"))
       //     new DisplayGerenteLoja(LNFacade).run();
    }
}