package dss.ui;

import dss.business.LNFacade;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class DisplayEstatisticas implements Runnable{
    private final LNFacade ln;
    private int nrRestaurante = -1;

    public DisplayEstatisticas(LNFacade ln){
        this.ln = ln;
    }

    public void showDisplayInicial(){
        boolean exists= false;
        String nrUtilizador = "";

        while(!exists){
            nrUtilizador = new InputDisplay<>("Insira número utilizador:", String.class).display();
            String pass= new InputDisplay<>("Insira a password:", String.class).display();
            if (nrUtilizador.equals("admin"))
                exists = !ln.authAdmin(nrUtilizador, pass);
            else
                exists = !ln.authGerente(nrUtilizador, pass);

        }

        if (nrUtilizador.equals("admin"))
            showAdmin(nrUtilizador);
        else{
            nrRestaurante = ln.getRestauranteGerente(nrUtilizador);
            showStatistics(false);
        }
    }

    public void showAdmin(String nr){
        Display opcoes  = new Display("Opcoes Administrador", true);
        opcoes.addOption("Ver Stats", () -> showStatistics(true));
        opcoes.addOption("Enviar Mensagem", () -> showEnviarMensagem(nr));
        opcoes.display();
    }

    public void showStatistics(boolean isAdmin){
        Display opcoes  = new Display("Opcoes Gerente de Loja", true);
        List<Integer> restaurantes = new ArrayList<>();


        if(isAdmin){
            restaurantes = ln.getRestaurantes();
        }
        else{
            restaurantes.add(nrRestaurante);
        }

        for(Integer id : restaurantes){
            opcoes.addInfoLine("------"+ln.getNomeRestaurante(id)+"-----");
            opcoes.addInfoLine("Faturacao (€):"+ ln.getFaturacao(id));
            Duration media = ln.getMediaPedido(id);
            long minutos = media.toMinutes();
            long segundos = media.minusMinutes(minutos).getSeconds();
            opcoes.addInfoLine("Tempo Médio Pedido: " + minutos + "m " + segundos + "s");
        }

        opcoes.display();
    }

    public void showEnviarMensagem(String nr){
        Display opcoes  = new Display("Enviar Mensagem", true);
        String mensagem = new InputDisplay<>("Insira número utilizador:", String.class).display();

        opcoes.addInfoLine(ln.enviaMensagem(mensagem, ln.getAdminName(nr)));
        opcoes.display();
    }

    @Override
    public void run() {
        showDisplayInicial();
    }
}
