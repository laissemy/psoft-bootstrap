public class Usuario implements ObserverDisponibilidade, ObserverPromocao {
    private String nome;
    private String username;

    public Usuario(String nome, String username) {
        this.nome = nome;
        this.username = username;
    }

    @Override
    public void notificarDisponibilidade(Produto p) {
        System.out.println("[Usuário - " + username + "] Produto disponível: " + p
                + " | link: " + p.getLink());
    }

    @Override
    public void notificarPromo(Promocao p) {
        System.out.println("[Usuário - " + username + "] Promoção de " + p.getProduto()
                + " | link: " + p.getLink() + " | cupom: " + p.getCodigo());
    }
}
