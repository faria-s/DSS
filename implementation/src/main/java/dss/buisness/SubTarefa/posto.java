package dss.buisness.SubTarefa;
import java.util.ArrayDeque;
import java.util.Queue;


public class posto {
    private int id;
    private String descricao;
    private funcionario funcionario;
    private Queue<tarefa> tarefas;


    public posto(int idPostos, String descricao, funcionario funcionario) {
        this.id = idPostos;
        this.descricao = descricao;
        this.funcionario = funcionario;
        this.tarefas = new ArrayDeque<tarefa>();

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

    public void tarefaRealizada(){
        this.tarefas.remove();
    }

    public void adiarTarefa() {
        if (!this.tarefas.isEmpty()) {
            tarefa tarefa = this.tarefas.remove();
            this.tarefas.add(tarefa);
        }
    }

    @Override
    public String toString() {
        return "posto{" +
                "descricao='" + descricao + '\'' +
                ", funcionario=" + (funcionario != null ? funcionario.toString() : "null") +
                '}';
    }
}
