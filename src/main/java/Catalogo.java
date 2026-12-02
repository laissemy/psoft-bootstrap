import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Catalogo {
    private final Map<Integer, Item> itens = new LinkedHashMap<>();

    public Produto cadastrarProduto(int cod, String nome, double valor, String descricao) {
        validarCod(cod);
        Produto p = new Produto(cod, nome, valor, descricao);
        itens.put(cod, p);
        return p;
    }

    public Kit cadastrarKit(int cod, String nome, String descricao, double desconto) {
        validarCod(cod);
        Kit k = new Kit(cod, nome, descricao, desconto);
        itens.put(cod, k);
        return k;
    }

    public Kit cadastrarKit(int cod, String nome, String descricao) {
        return cadastrarKit(cod, nome, descricao, 0.0);
    }

    public void adicionarAoKit(int codKit, int codItem) {
        Kit kit = getKit(codKit);
        Item item = getProduto(codItem);
        if (item instanceof Kit k) {
            kit.addKit(k);
        } else {
            kit.addProduto((Produto) item);
        }
    }

    public void removerDoKit(int codKit, int codItem) {
        Kit kit = getKit(codKit);
        Item item = getProduto(codItem);
        if (item instanceof Kit k) {
            kit.removerKit(k);
        } else {
            kit.removerProduto((Produto) item);
        }
    }

    public Item getProduto(int cod) {
        Item item = itens.get(cod);
        if (item == null) {
            throw new IllegalArgumentException("item " + cod + " não encontrado");
        }
        return item;
    }

    public double getValor(int cod) {
        return getProduto(cod).getValor();
    }

    public boolean verificarKit(int cod) {
        return itens.get(cod) instanceof Kit;
    }

    public String listar() {
        return itens.values().stream()
                .map(Item::listar)
                .collect(Collectors.joining("\n"));
    }

    private Kit getKit(int cod) {
        if (!verificarKit(cod)) {
            throw new IllegalArgumentException(cod + " não é um kit");
        }
        return (Kit) itens.get(cod);
    }

    private void validarCod(int cod) {
        if (itens.containsKey(cod)) {
            throw new IllegalArgumentException("já existe um item com código " + cod);
        }
    }
}