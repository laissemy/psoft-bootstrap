import java.util.Locale;

public class Produto implements Item {
    private final int cod;
    private final String nome;
    private final double valor;
    private final String descricao;

    public Produto(int cod, String nome, double valor, String descricao) {
        if (valor < 0) {
            throw new IllegalArgumentException("valor não pode ser negativo");
        }
        this.cod = cod;
        this.nome = nome;
        this.valor = valor;
        this.descricao = descricao;
    }

    @Override
    public int getCod() {
        return cod;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getValor() {
        return valor;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String listar(int nivel) {
        return "  ".repeat(nivel)
                + String.format(Locale.forLanguageTag("pt-BR"),
                        "- [%d] %s: R$ %.2f (%s)", cod, nome, valor, descricao);
    }
}