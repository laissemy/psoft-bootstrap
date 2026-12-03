import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Monitor implements SubjectMonitora {
    private Map<Produto, List<ObserverDisponibilidade>> obsDisponibilidade = new HashMap<>();
    private Map<Promocao, List<ObserverPromocao>> obsPromocao = new HashMap<>();

    @Override
    public void registraDisponibilidade(Produto p, ObserverDisponibilidade o) {
        obsDisponibilidade.computeIfAbsent(p, k -> new ArrayList<>()).add(o);
    }

    @Override
    public void removeDisponibilidade(Produto p, ObserverDisponibilidade o) {
        List<ObserverDisponibilidade> lista = obsDisponibilidade.get(p);
        if (lista != null) {
            lista.remove(o);
        }
    }

    @Override
    public void registraPromocao(Promocao p, ObserverPromocao o) {
        obsPromocao.computeIfAbsent(p, k -> new ArrayList<>()).add(o);
    }

    @Override
    public void removePromocao(ObserverPromocao o) {
        for (List<ObserverPromocao> lista : obsPromocao.values()) {
            lista.remove(o);
        }
    }

    public void notificarDisponibilidade(Produto p) {
        p.setDisponivel(true);
        for (ObserverDisponibilidade o : new ArrayList<>(obsDisponibilidade.getOrDefault(p, List.of()))) {
            o.notificarDisponibilidade(p);
        }
    }

    public void notificarPromocao(Promocao promo) {
        for (ObserverPromocao o : new ArrayList<>(obsPromocao.getOrDefault(promo, List.of()))) {
            o.notificarPromo(promo);
        }
    }
}
