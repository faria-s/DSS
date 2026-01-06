package dss.business.SubTarefa;

public class OpcoesTarefa {
    private String descricao;
    private String tipoPosto;
    private String ingredienteNome;
    private int duracao;

    public OpcoesTarefa(String ingredienteNome, String descricao, int duracao, String tipoPosto) {
        this.ingredienteNome = ingredienteNome;
        this.descricao = descricao;
        this.duracao = duracao;
        this.tipoPosto = tipoPosto;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getDuracao() {
        return duracao;
    }

    public String getTipoPosto() {
        return tipoPosto;
    }

}
