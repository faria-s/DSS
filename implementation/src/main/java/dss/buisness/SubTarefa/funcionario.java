package dss.buisness.SubTarefa;

public class funcionario {
    private int id;
    private String nome;

    public funcionario() {
    }

    public funcionario(String nome) {
        this.nome = nome;
    }

    public funcionario(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public funcionario(funcionario other) {
        this.id = other.id;
        this.nome = other.nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
