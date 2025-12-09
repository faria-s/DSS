package dss.buisness;

import dss.buisness.SubEstatisticas.GesEstatisticasFacade;
import dss.buisness.SubEstatisticas.IGesEstatisticas;
import dss.buisness.SubPedido.GesPedidoFacade;
import dss.buisness.SubPedido.IGesPedido;
import dss.buisness.SubTarefa.GesTarefaFacade;
import dss.buisness.SubTarefa.IGesTarefa;

public class LNFacade {
    private IGesPedido        ssPedidos;
    private IGesEstatisticas ssEstatisticas;
    private IGesTarefa      ssTarefas;

    public LNFacade() {
        this.ssPedidos      = new GesPedidoFacade();
        this.ssEstatisticas = new GesEstatisticasFacade();
        this.ssTarefas      = new GesTarefaFacade();
    }


}
