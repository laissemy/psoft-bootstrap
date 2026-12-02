import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Kit implements Item {
    private final int cod;
    private final String nome;
    private final String descricao;
    private final double desconto;
    private final List<Item> produtos = new ArrayList<>();

    public Kit(int cod, String nome, String descricao, double desconto) {
        if (desconto < 0 || desconto > 1) {
            throw new IllegalArgumentException("descontodeve ser válido");
        }
        this.cod = cod;
        this.nome = nome;
        this.descricao = descricao;
        this.desconto = desconto;
    }

    public Kit(int cod, String nome, String descricao) {
        this(cod, nome, descricao, 0.0);
    }

    public void addProduto(Produto p) {
        produtos.add(p);
    }

    public boolean removerProduto(Produto p) {
        return produtos.remove(p);
    }

    public void addKit(Kit k) {
        if (k == this || k.contem(this)) {
            throw new IllegalArgumentException("kit não pode estar nele mesmo");
        }
        produtos.add(k);
    }

    public boolean removerKit(Kit k) {
        return produtos.remove(k);
    }

    @Override
    public double getValor() {
        double total = 0;
        for (Item i : produtos) {
            total += i.getValor();
        }
        return total * (1 - desconto);
    }

    @Override
    public String listar(int nivel) {
        StringBuilder sb = new StringBuilder();
        sb.append("  ".repeat(nivel))
          .append(String.format(Locale.forLanguageTag("pt-BR"),
                  "+ Kit [%d] %s: R$ %.2f", cod, nome, getValor()));
        for (Item i : produtos) {
            sb.append("\n").append(i.listar(nivel + 1));
        }
        return sb.toString();
    }

    private boolean contem(Kit procurado) {
        for (Item i : produtos) {
            if (i == procurado || (i instanceof Kit k && k.contem(procurado))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getCod() {
        return cod;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
}