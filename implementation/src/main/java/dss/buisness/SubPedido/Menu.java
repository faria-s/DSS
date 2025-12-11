package dss.buisness.SubPedido;


import java.util.List;

public class Menu {
    private Produto pratoPrincipal;
    private Produto acompanhamento;
    private Produto bebida;
    private int preco;

    public Menu () {
        this.pratoPrincipal = new Produto();
        this.acompanhamento = new Produto();
        this.bebida = new Produto();
    }

    public Menu(Produto pratoPrincipal, Produto batatas, Produto bebida) {
        this.pratoPrincipal = pratoPrincipal;
        this.acompanhamento = batatas;
        this.bebida = bebida;
    }

    public Produto getPratoPrincipal() {
        return this.pratoPrincipal;
    }

    public int getPreco() {
        return this.preco;
    }

    public void setPratoPrincipal(Produto pratoPrincipal) {
        this.pratoPrincipal = pratoPrincipal;
    }

    public Produto getAcompanhamento() {
        return this.acompanhamento;
    }

    public void setAcompanhamento(Produto acompanhamento) {
        this.acompanhamento = acompanhamento;
    }

    public Produto getBebida() {
        return this.bebida;
    }

    public void setBebida(Produto bebida) {
        this.bebida = bebida;
    }

    public List<Produto> getComponentes() {
        return List.of(this.pratoPrincipal, this.acompanhamento, this.bebida);
    }

}
