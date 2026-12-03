public class AgenteRecomendacao implements ObserverPromocao {
    private String nome;
    private String cpf;

    public AgenteRecomendacao(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    @Override
    public void notificarPromo(Promocao p) {
        System.out.println("[Recomendação - " + nome + "] Promoção de "
                + p.getProduto() + " (atualizando recomendados)");
    }
}
