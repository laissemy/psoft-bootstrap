import java.util.ArrayList;
import java.util.List;

public class Loja {
    private int cod;
    private String nome;
    private List<Produto> produtos;
    private double frete;

    public Loja(int cod, String nome, double frete) {
        this.cod = cod;
        this.nome = nome;
        this.frete = frete;
        this.produtos = new ArrayList<>();
    }

    public void addProduto(Produto p) {
        produtos.add(p);
    }

    public double getFrete() {
        return frete;
    }

    public List<Produto> produtos() {
        return produtos;
    }

    public boolean temProduto(Produto p) {
        return produtos.contains(p);
    }

    public String getNome() {
        return nome;
    }
}
