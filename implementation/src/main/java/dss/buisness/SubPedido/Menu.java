package dss.buisness.SubPedido;


import java.util.List;

public class Menu {
    private Produto pratoPrincipal;
    private Produto acompanhamento;
    private Produto bebida;
    private float preco;

    public Menu () {
        this.pratoPrincipal = new Produto();
        this.acompanhamento = new Produto();
        this.bebida = new Produto();
        this.preco = 0;
    }

    public Menu(Produto pratoPrincipal, Produto batatas, Produto bebida, float preco) {
        this.pratoPrincipal = pratoPrincipal;
        this.acompanhamento = batatas;
        this.bebida = bebida;
        this.preco = preco;
    }

    public Produto getPratoPrincipal() {
        return this.pratoPrincipal;
    }

    public float getPreco() {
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
