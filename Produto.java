public class Produto {
    private int cod;
    private String nome;
    private double valor;
    private String categoria;
    private String link;
    private boolean disponivel;

    public Produto(int cod, String nome, double valor, String categoria) {
        this.cod = cod;
        this.nome = nome;
        this.valor = valor;
        this.categoria = categoria;
        this.disponivel = false;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Produto(" + cod + ", " + nome + ")";
    }
}
