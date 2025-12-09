package dss.buisness.SubTarefa;

public class funcionario {
    private String nome;

    public funcionario() {
    }

    public funcionario(String nome) {
        this.nome = nome;
    }

    public funcionario(funcionario other) {
        this.nome = other.nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "funcionario{" +
                "nome='" + nome + '\'' +
                '}';
    }
}
