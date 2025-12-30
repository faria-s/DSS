package dss.buisness.SubAdministracao;

public class Restaurante {
        private int id;
        private String nome;
        private String administardor;

        public Restaurante(int id, String nome, String administardor) {
            this.id = id;
            this.nome = nome;
            this.administardor = administardor;
        }


        public int getId() {
            return id;
        }

    public String getNome() {
        return nome;
    }
}
