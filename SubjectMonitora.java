public interface SubjectMonitora {
    
    void registraDisponibilidade(Produto p, ObserverDisponibilidade o);
    void removeDisponibilidade(Produto p, ObserverDisponibilidade o);
    void registraPromocao(Promocao p, ObserverPromocao o);
    void removePromocao(ObserverPromocao o);
}

