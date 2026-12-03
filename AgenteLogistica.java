public class AgenteLogistica implements ObserverDisponibilidade {
    private String nome;
    private String cpf;

    public AgenteLogistica(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    @Override
    public void notificarDisponibilidade(Produto p) {
        System.out.println("[Logística - " + nome + "] Produto disponível: " + p
                + " (calculando melhor opção de entrega)");
    }
}