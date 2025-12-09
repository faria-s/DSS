package dss.buisness.SubTarefa;

public class posto {
    private String descricao;
    private funcionario funcionario;

    public posto() {
    }

    public posto(String descricao) {
        this.descricao = descricao;
    }

    public posto(String descricao, funcionario funcionario) {
        this.descricao = descricao;
        this.funcionario = funcionario;
    }

    public posto(posto other) {
        this.descricao = other.descricao;
        this.funcionario = other.funcionario != null ? new funcionario(other.funcionario) : null;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(funcionario funcionario) {
        this.funcionario = funcionario;
    }

    @Override
    public String toString() {
        return "posto{" +
                "descricao='" + descricao + '\'' +
                ", funcionario=" + (funcionario != null ? funcionario.toString() : "null") +
                '}';
    }
}
