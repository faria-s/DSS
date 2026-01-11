package dss.ui;

import dss.business.LNFacade;

import java.util.List;

public class DisplayFuncionario implements Runnable {
    private final LNFacade ln;
    private int posto = -1;

    public DisplayFuncionario(LNFacade ln) {
        this.ln = ln;
    }

    public void showDisplayInicial() {
        boolean exists = false;
        String nrUtilizador = "";

        while (!exists) {
            nrUtilizador = new InputDisplay<>("Insira número Funcionário (F02):", String.class).display();
            String pass = new InputDisplay<>("Insira a password (senha2):", String.class).display();
            exists = ln.authFuncionario(nrUtilizador, pass);
        }

        posto = ln.getPostoFuncionario(nrUtilizador);

        showTarefas();
    }

    public void showTarefas() {
        Display tarefas = new Display("Tarefas", false);
        List<Integer> tarefasAFazer = ln.listaTarefasAFazer(posto);
        List<Integer> tarefasEmEspera = ln.listaTarefasEmEspera(posto);

        if (tarefasAFazer != null && !tarefasAFazer.isEmpty()) {
            tarefas.addInfoLine("--A Fazer--");
            for (Integer tarefa : tarefasAFazer) {
                tarefas.addInfoLine(ln.getTarefaDescricao(tarefa));
            }

        }

        if (tarefasEmEspera != null && !tarefasEmEspera.isEmpty()) {
            tarefas.addInfoLine("\n--EmEspera--");
            for (Integer tarefa : tarefasEmEspera) {
                tarefas.addInfoLine(ln.getTarefaDescricao(tarefa));
            }
        }

        if ((tarefasEmEspera == null && tarefasAFazer == null)
                || (tarefasEmEspera.isEmpty() && tarefasAFazer.isEmpty())) {
            tarefas.addInfoLine("Posto sem tarefas");
            tarefas.addOption("Sair", () -> System.exit(0));
        } else {
            tarefas.addInfoLine("\n");

            if (tarefasAFazer != null && !tarefasAFazer.isEmpty()){
                tarefas.addOption("Começar Tarefa", () -> showFazerTarefa(tarefasAFazer.get(0)));
                tarefas.addOption("Adiar Tarefa", ()  -> showAdiarTarefa(tarefasAFazer.get(0)) );
            }
            if (!tarefasEmEspera.isEmpty())
                tarefas.addOption("Resumir Tarefa", () -> showFazerTarefa(tarefasEmEspera.get(0)));
            tarefas.addOption("Sair", () -> System.exit(0));
        }

        tarefas.display();
    }

    public void showFazerTarefa(int idTarefa) {
        Display fazerTarefa = new Display(ln.getTarefaDescricao(idTarefa), false);

        boolean tarefaStarted = ln.comecarTarefa(idTarefa, posto);


        if (tarefaStarted) {
            String nota = ln.getNotaPedidoTarefa(idTarefa);
            if (nota.length() > 0) {
                fazerTarefa.addInfoLine("--Nota Pedido--");
                fazerTarefa.addInfoLine(nota);
            } else {
                fazerTarefa.addInfoLine("Pedido sem notas");
            }
            fazerTarefa.addOption("Terminar Tarefa", () -> {
                ln.terminarTarefa(posto, idTarefa);
                showTarefas();
            });
        } else {
            fazerTarefa.addInfoLine("Tarefa Suspensa");
            fazerTarefa.addOption("Voltar Menu Tarefas", this::showTarefas);
        }

        fazerTarefa.display();
    }

    public void showAdiarTarefa(int idTarefa){
        Display tarefas = new Display("Suspender Tarefa", false);
        this.ln.adiarTarefa(idTarefa, posto);
        tarefas.addInfoLine("Tarefa suspensa");
        tarefas.addOption("Voltar Menu Tarefas", this::showTarefas);
        tarefas.display();
    }


    public void run() {
        showDisplayInicial();
    }
}
